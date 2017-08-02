package com.jlearn.model.users;

/**
 *
 * This class stores user's information.
 *
 */
public class UserImpl implements User {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private final String      name;
    private final String      surname;
    private final String      nickname;
    private final int         age;
    private final String      email;
    private final String      tel;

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
     * @param email
     *            user's email address
     * @param tel
     *            user's telephone number
     */
    public UserImpl(final String name, final String surname, final String nickname, final int age, final String email,
            final String tel) {
        this.name = name;
        this.surname = surname;
        this.nickname = nickname;
        this.age = age;
        this.tel = tel;
        this.email = email;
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

    @Override
    public String getEmail() {

        return this.email;
    }

    @Override
    public String getTel() {

        return this.tel;
    }

}
