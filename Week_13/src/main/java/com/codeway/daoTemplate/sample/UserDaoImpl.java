package com.codeway.daoTemplate.sample;

import java.sql.Timestamp;

import com.codeway.daoTemplate.dao.GenericDaoImpl;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());
	}

	public User getUserByMobileNo(String mobile) throws Exception {
		return getSingleEntity("mobile=?", mobile);
	}

	public static void main(String[] args) throws Exception {

		UserDaoImpl userDao = new UserDaoImpl();

		// 1. CREATE
		User user = new User();
		user.setEmail("test@abc1.com");
		user.setName("user 2");
		user.setMobile("999999998");
		user.setCreated(new Timestamp(System.currentTimeMillis()));
		userDao.save(user);
		System.out.println("CREATE berhasil, id = " + user.getId());

		// 2. READ
		User existing = userDao.getUserByMobileNo("999999998");
		System.out.println("READ nama = " + existing.getName() + ", email = " + existing.getEmail());

		// 3. UPDATE
		existing.setName("user 2 updated");
		existing.setEmail("updated@abc1.com");
		existing.setModified(new Timestamp(System.currentTimeMillis()));
		userDao.update(existing);

		User afterUpdate = userDao.get(existing.getId());
		System.out.println("UPDATE berhasil, nama = " + afterUpdate.getName() + ", email = " + afterUpdate.getEmail());

		// 4. DELETE
		userDao.remove(existing.getId());

		User afterDelete = userDao.get(existing.getId());
		if (afterDelete == null) {
			System.out.println("DELETE berhasil, data dengan id " + existing.getId() + " sudah tidak ada");
		} else {
			System.out.println("DELETE gagal, data masih ada");
		}
		System.out.println("Jumlah data tersisa = " + userDao.getAll().size());
	}
}