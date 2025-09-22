package senior.dao;

import senior.util.JDBCutilV2;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BaseDao {
    public int executeUpdate(String sql, Object...params) throws SQLException {
//        使用JDBCutil2 获取连接
        Connection connection = JDBCutilV2.getConnection();

//        预编译sql
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

//        为占位符赋值，并执行
        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i+1, params[i]);
        }
        int i = preparedStatement.executeUpdate();

//        释放资源
        preparedStatement.close();
        if (connection.getAutoCommit()){
            connection.close();
        }
//        返回
        return i;
    }

    public <T> List<T> executeQuery(Class<T> clazz, String sql, Object... params) throws SQLException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        Connection connection = JDBCutilV2.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i+1, params[i]);
        }

        ResultSet resultSet = preparedStatement.executeQuery();
        ResultSetMetaData metaData = resultSet.getMetaData();

        int columnCount = metaData.getColumnCount();
        List<T> list = new ArrayList<>();
        while (resultSet.next()){
            T t = clazz.newInstance();//创建对象
            for (int i = 1; i <= columnCount; i++) {
                Object value = resultSet.getObject(i);
                String columnLabel = metaData.getColumnLabel(i);

                Field declaredField = clazz.getDeclaredField(columnLabel);

                declaredField.setAccessible(true);
                declaredField.set(t, value);
            }
            list.add(t);
        }

        resultSet.close();
        preparedStatement.close();
        if (connection.getAutoCommit()){
            connection.close();
        }

        return list;
    }

    public <T> T executeQueryBean(Class clazz, String sql, Object... params) throws SQLException, NoSuchFieldException, InstantiationException, IllegalAccessException {
        List<T> list=this.executeQuery(clazz, sql, params);
        if (list==null||list.size()==0){
            return null;
        }
        return list.get(0);
    }
}
