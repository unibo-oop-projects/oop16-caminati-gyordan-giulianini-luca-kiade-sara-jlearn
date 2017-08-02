package com.jlearn.model.users;

import java.io.Serializable;

/**
 *
 * The user is actually the player.
 *
 */
public interface User extends Serializable {

    /**
     *
     * @return user's nickname
     */
    String getNickname();

    /**
     *
     * @return user's name
     */
    String getName();

    /**
     *
     * @return user's surname
     */
    String getSurname();

    /**
     *
     * @return user's age
     */
    int getAge();

    /**
     *
     * @return user's email address
     */
    String getEmail();

    /**
     *
     * @return user's telephone number
     */
    String getTel();

}
