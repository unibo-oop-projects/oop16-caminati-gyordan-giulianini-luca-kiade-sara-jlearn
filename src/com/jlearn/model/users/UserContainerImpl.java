package com.jlearn.model.users;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * This class stores user's anagraphic.
 *
 */
public class UserContainerImpl implements UserContainer {

    private final List<User> userList;
    private User             actUser;

    /**
     *
     * This class stores user's anagraphic.
     *
     */
    public UserContainerImpl() {
        this.userList = new ArrayList<>();
        this.actUser = null;
    }

    /**
     *
     * @param user
     *            the actual {@link User}
     */
    @Override
    public void setActUser(final User user) {
        this.actUser = user;
    }

    @Override
    public void loadAllUser(final List<User> lis) {
        // TODO Auto-generated method stub

    }

    @Override
    public List<User> readAllUser() {
        return this.userList;
        // TODO Auto-generated method stub

    }

    @Override
    public Optional<User> getActualUser() {

        return Optional.of(this.actUser);
    }

    @Override
    public void setAllUser(final List<User> lis) {
        this.userList.clear();
        this.userList.addAll(lis);
    }

}
