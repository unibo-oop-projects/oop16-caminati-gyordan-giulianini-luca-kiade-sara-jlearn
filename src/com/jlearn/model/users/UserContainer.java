package com.jlearn.model.users;

import java.util.List;
import java.util.Optional;

/**
 *
 * This class contains the user of the app.
 *
 */
public interface UserContainer {
    /**
     * Save all {@link User}.
     *
     * @param lis
     *            All {@link User} to save.
     */
    void loadAllUser(List<User> lis);

    /**
     * @return Return all {@link User}
     */
    List<User> readAllUser();

    /**
     *
     * return the an {@link Optional} of the {@link User} if is selected.
     *
     * @return the actual user.
     */
    Optional<User> getActualUser();

    /**
     * Set the actual {@link User} using app.
     *
     * @param user
     *            the {@link User} to set.
     */

    void setActUser(User user);

    /**
     * Set all {@link User}.
     *
     * @param lis
     *            the lis to add.
     */
    void setAllUser(List<User> lis);

}
