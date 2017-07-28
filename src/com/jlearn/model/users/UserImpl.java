package com.jlearn.model.users;

import java.io.Serializable;

/**
 *
 * This class stores user's anagraphic.
 *
 */
public class UserImpl implements User, Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private final String      name;
    private final String      surname;
    private final String      nickname;
    private final int         age;

    /**
     *
     * @param name
     *            user's name
     * @param surname
     *            user's surname
     * @param nickname
     *            user's nickname
     * @param age
     *            user's age
     */
    public UserImpl(final String name, final String surname, final String nickname, final int age) {
        this.name = name;
        this.surname = surname;
        this.nickname = nickname;
        this.age = age;
    }

    @Override
    public String getNickname() {

        return this.nickname;
    }

    @Override
    public String getName() {

        return this.name;
    }

    @Override
    public String getSurname() {

        return this.surname;
    }

    @Override
    public int getAge() {

        return this.age;
    }

}
