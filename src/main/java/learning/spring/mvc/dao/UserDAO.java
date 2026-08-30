package learning.spring.mvc.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import learning.spring.mvc.model.User;
import net.bytebuddy.asm.Advice.OffsetMapping.ForOrigin.Renderer.ForReturnTypeName;

@Repository
public class UserDAO {

	@Autowired
	public HibernateTemplate hibernateTemplate;
	
	public void addUser(User user) {
		hibernateTemplate.save(user);
	}
	
	public List<User> getAllUsers(){
		return hibernateTemplate.loadAll(User.class);
	}
	
	public User getUserById(int userId) {
		return hibernateTemplate.get(User.class, userId);
	}
	
	public User updateUser(User user) {
		hibernateTemplate.update(user);
		return user;
	}
	
	public void DeleteUser(User user) {
		hibernateTemplate.delete(user);
	}
	
	public User validateUser(String username, String password) {
	    return hibernateTemplate.execute(session -> {
	        String hql = "FROM User WHERE username = :username AND password = :password";

	        return session.createQuery(hql, User.class)
	                .setParameter("username", username)
	                .setParameter("password", password)
	                .uniqueResult();
	    });
	}
}
