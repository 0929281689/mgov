package com.tist.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.tist.domain.Deputy;
import com.tist.domain.User;
import com.tist.repository.DeputyRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DeputyService;

@Transactional
@Service("com.tist.service.impl.DeputyServiceImpl")
public class DeputyServiceImpl extends CrudServiceImpl<Deputy, String>
    implements DeputyService {

    private DeputyRepository repository;

    @Resource
    public void setRepository(DeputyRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public Deputy fetchAndUpdateBy(Deputy source) {
        return source;
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }

    @Override
    public List<User> findCurrentBusyUsersByDeputyUser(User deputyUser) {
        List<User> busyUsers = new ArrayList<>();
        findCurrentBusyUsersByDeputyUser(deputyUser, busyUsers);
        return busyUsers;
    }

    /**
     * 遞迴尋找代理的對象，這個方法相當危險，因為資料有可能導致無窮迴圈，盡量將防護做好
     * 
     * @param deputyUser
     *            代理人
     * @param busyUsers
     *            存放代理的對象
     */
    private void findCurrentBusyUsersByDeputyUser(User deputyUser, List<User> busyUsers) {
        // 避免無窮遞迴
        if (Thread.currentThread().getStackTrace().length > 500) {
            return;
        }

        List<User> users = repository.findUsersByDeputyUserAndDate(deputyUser,
            LocalDate.now());
        for (User user : users) {
            if (null == user || user.equals(deputyUser) || busyUsers.contains(user)) {
                continue;
            }
            busyUsers.add(user);
            findCurrentBusyUsersByDeputyUser(user, busyUsers);
        }
    }

}
