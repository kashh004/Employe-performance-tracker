package com.sixthsense.ept.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.sixthsense.ept.data.entity.Performance;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PerformanceDao_Impl implements PerformanceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Performance> __insertionAdapterOfPerformance;

  private final EntityDeletionOrUpdateAdapter<Performance> __deletionAdapterOfPerformance;

  private final EntityDeletionOrUpdateAdapter<Performance> __updateAdapterOfPerformance;

  public PerformanceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPerformance = new EntityInsertionAdapter<Performance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `performance` (`id`,`employeeId`,`date`,`qualityScore`,`timelinessScore`,`attendanceScore`,`communicationScore`,`innovationScore`,`overallRating`,`remarks`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Performance entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getEmployeeId());
        statement.bindString(3, entity.getDate());
        statement.bindDouble(4, entity.getQualityScore());
        statement.bindDouble(5, entity.getTimelinessScore());
        statement.bindDouble(6, entity.getAttendanceScore());
        statement.bindDouble(7, entity.getCommunicationScore());
        statement.bindDouble(8, entity.getInnovationScore());
        statement.bindDouble(9, entity.getOverallRating());
        statement.bindString(10, entity.getRemarks());
      }
    };
    this.__deletionAdapterOfPerformance = new EntityDeletionOrUpdateAdapter<Performance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `performance` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Performance entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPerformance = new EntityDeletionOrUpdateAdapter<Performance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `performance` SET `id` = ?,`employeeId` = ?,`date` = ?,`qualityScore` = ?,`timelinessScore` = ?,`attendanceScore` = ?,`communicationScore` = ?,`innovationScore` = ?,`overallRating` = ?,`remarks` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Performance entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getEmployeeId());
        statement.bindString(3, entity.getDate());
        statement.bindDouble(4, entity.getQualityScore());
        statement.bindDouble(5, entity.getTimelinessScore());
        statement.bindDouble(6, entity.getAttendanceScore());
        statement.bindDouble(7, entity.getCommunicationScore());
        statement.bindDouble(8, entity.getInnovationScore());
        statement.bindDouble(9, entity.getOverallRating());
        statement.bindString(10, entity.getRemarks());
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Performance performance,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPerformance.insertAndReturnId(performance);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Performance performance,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPerformance.handle(performance);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Performance performance,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPerformance.handle(performance);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Performance>> getPerformanceByEmployee(final long employeeId) {
    final String _sql = "SELECT * FROM performance WHERE employeeId = ? ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance"}, new Callable<List<Performance>>() {
      @Override
      @NonNull
      public List<Performance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfQualityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "qualityScore");
          final int _cursorIndexOfTimelinessScore = CursorUtil.getColumnIndexOrThrow(_cursor, "timelinessScore");
          final int _cursorIndexOfAttendanceScore = CursorUtil.getColumnIndexOrThrow(_cursor, "attendanceScore");
          final int _cursorIndexOfCommunicationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "communicationScore");
          final int _cursorIndexOfInnovationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "innovationScore");
          final int _cursorIndexOfOverallRating = CursorUtil.getColumnIndexOrThrow(_cursor, "overallRating");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final List<Performance> _result = new ArrayList<Performance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Performance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final float _tmpQualityScore;
            _tmpQualityScore = _cursor.getFloat(_cursorIndexOfQualityScore);
            final float _tmpTimelinessScore;
            _tmpTimelinessScore = _cursor.getFloat(_cursorIndexOfTimelinessScore);
            final float _tmpAttendanceScore;
            _tmpAttendanceScore = _cursor.getFloat(_cursorIndexOfAttendanceScore);
            final float _tmpCommunicationScore;
            _tmpCommunicationScore = _cursor.getFloat(_cursorIndexOfCommunicationScore);
            final float _tmpInnovationScore;
            _tmpInnovationScore = _cursor.getFloat(_cursorIndexOfInnovationScore);
            final float _tmpOverallRating;
            _tmpOverallRating = _cursor.getFloat(_cursorIndexOfOverallRating);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            _item = new Performance(_tmpId,_tmpEmployeeId,_tmpDate,_tmpQualityScore,_tmpTimelinessScore,_tmpAttendanceScore,_tmpCommunicationScore,_tmpInnovationScore,_tmpOverallRating,_tmpRemarks);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Float> getAverageRating(final long employeeId) {
    final String _sql = "SELECT AVG(overallRating) FROM performance WHERE employeeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance"}, new Callable<Float>() {
      @Override
      @Nullable
      public Float call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Float _result;
          if (_cursor.moveToFirst()) {
            final Float _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getFloat(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<EmployeeRating>> getTopPerformers(final int limit) {
    final String _sql = "\n"
            + "        SELECT e.id, e.name, e.department, AVG(p.overallRating) as avgRating\n"
            + "        FROM employees e \n"
            + "        LEFT JOIN performance p ON e.id = p.employeeId\n"
            + "        GROUP BY e.id\n"
            + "        ORDER BY avgRating DESC\n"
            + "        LIMIT ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"employees",
        "performance"}, new Callable<List<EmployeeRating>>() {
      @Override
      @NonNull
      public List<EmployeeRating> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfName = 1;
          final int _cursorIndexOfDepartment = 2;
          final int _cursorIndexOfAvgRating = 3;
          final List<EmployeeRating> _result = new ArrayList<EmployeeRating>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EmployeeRating _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpDepartment;
            _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            final Float _tmpAvgRating;
            if (_cursor.isNull(_cursorIndexOfAvgRating)) {
              _tmpAvgRating = null;
            } else {
              _tmpAvgRating = _cursor.getFloat(_cursorIndexOfAvgRating);
            }
            _item = new EmployeeRating(_tmpId,_tmpName,_tmpDepartment,_tmpAvgRating);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<EmployeeRating>> getLowPerformers(final int limit) {
    final String _sql = "\n"
            + "        SELECT e.id, e.name, e.department, AVG(p.overallRating) as avgRating\n"
            + "        FROM employees e \n"
            + "        LEFT JOIN performance p ON e.id = p.employeeId\n"
            + "        GROUP BY e.id\n"
            + "        ORDER BY avgRating ASC\n"
            + "        LIMIT ?\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"employees",
        "performance"}, new Callable<List<EmployeeRating>>() {
      @Override
      @NonNull
      public List<EmployeeRating> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfName = 1;
          final int _cursorIndexOfDepartment = 2;
          final int _cursorIndexOfAvgRating = 3;
          final List<EmployeeRating> _result = new ArrayList<EmployeeRating>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EmployeeRating _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpDepartment;
            _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            final Float _tmpAvgRating;
            if (_cursor.isNull(_cursorIndexOfAvgRating)) {
              _tmpAvgRating = null;
            } else {
              _tmpAvgRating = _cursor.getFloat(_cursorIndexOfAvgRating);
            }
            _item = new EmployeeRating(_tmpId,_tmpName,_tmpDepartment,_tmpAvgRating);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<DepartmentRating>> getDepartmentRatings() {
    final String _sql = "\n"
            + "        SELECT e.department, AVG(p.overallRating) as avgRating\n"
            + "        FROM employees e\n"
            + "        LEFT JOIN performance p ON e.id = p.employeeId\n"
            + "        GROUP BY e.department\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"employees",
        "performance"}, new Callable<List<DepartmentRating>>() {
      @Override
      @NonNull
      public List<DepartmentRating> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDepartment = 0;
          final int _cursorIndexOfAvgRating = 1;
          final List<DepartmentRating> _result = new ArrayList<DepartmentRating>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DepartmentRating _item;
            final String _tmpDepartment;
            _tmpDepartment = _cursor.getString(_cursorIndexOfDepartment);
            final Float _tmpAvgRating;
            if (_cursor.isNull(_cursorIndexOfAvgRating)) {
              _tmpAvgRating = null;
            } else {
              _tmpAvgRating = _cursor.getFloat(_cursorIndexOfAvgRating);
            }
            _item = new DepartmentRating(_tmpDepartment,_tmpAvgRating);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Performance>> getAllPerformance() {
    final String _sql = "SELECT * FROM performance ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"performance"}, new Callable<List<Performance>>() {
      @Override
      @NonNull
      public List<Performance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfQualityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "qualityScore");
          final int _cursorIndexOfTimelinessScore = CursorUtil.getColumnIndexOrThrow(_cursor, "timelinessScore");
          final int _cursorIndexOfAttendanceScore = CursorUtil.getColumnIndexOrThrow(_cursor, "attendanceScore");
          final int _cursorIndexOfCommunicationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "communicationScore");
          final int _cursorIndexOfInnovationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "innovationScore");
          final int _cursorIndexOfOverallRating = CursorUtil.getColumnIndexOrThrow(_cursor, "overallRating");
          final int _cursorIndexOfRemarks = CursorUtil.getColumnIndexOrThrow(_cursor, "remarks");
          final List<Performance> _result = new ArrayList<Performance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Performance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final float _tmpQualityScore;
            _tmpQualityScore = _cursor.getFloat(_cursorIndexOfQualityScore);
            final float _tmpTimelinessScore;
            _tmpTimelinessScore = _cursor.getFloat(_cursorIndexOfTimelinessScore);
            final float _tmpAttendanceScore;
            _tmpAttendanceScore = _cursor.getFloat(_cursorIndexOfAttendanceScore);
            final float _tmpCommunicationScore;
            _tmpCommunicationScore = _cursor.getFloat(_cursorIndexOfCommunicationScore);
            final float _tmpInnovationScore;
            _tmpInnovationScore = _cursor.getFloat(_cursorIndexOfInnovationScore);
            final float _tmpOverallRating;
            _tmpOverallRating = _cursor.getFloat(_cursorIndexOfOverallRating);
            final String _tmpRemarks;
            _tmpRemarks = _cursor.getString(_cursorIndexOfRemarks);
            _item = new Performance(_tmpId,_tmpEmployeeId,_tmpDate,_tmpQualityScore,_tmpTimelinessScore,_tmpAttendanceScore,_tmpCommunicationScore,_tmpInnovationScore,_tmpOverallRating,_tmpRemarks);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
