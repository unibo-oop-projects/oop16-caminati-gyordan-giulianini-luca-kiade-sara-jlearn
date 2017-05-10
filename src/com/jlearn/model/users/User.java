package com.jlearn.model.users;
/**
 * 
 * The user is actually the player. 
 *
 */
public interface User {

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

}
