package com.example.botellon;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class BotellonDao_Impl implements BotellonDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BotellonRecord> __insertionAdapterOfBotellonRecord;

  private final SharedSQLiteStatement __preparedStmtOfResetData;

  private final SharedSQLiteStatement __preparedStmtOfCleanOldRecords;

  public BotellonDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBotellonRecord = new EntityInsertionAdapter<BotellonRecord>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `botellon_table` (`id`,`date`,`sold`,`paid`,`pending`,`pending7500`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, BotellonRecord value) {
        stmt.bindLong(1, value.getId());
        if (value.getDate() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getDate());
        }
        stmt.bindLong(3, value.getSold());
        stmt.bindLong(4, value.getPaid());
        stmt.bindLong(5, value.getPending());
        stmt.bindLong(6, value.getPending7500());
      }
    };
    this.__preparedStmtOfResetData = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM botellon_table";
        return _query;
      }
    };
    this.__preparedStmtOfCleanOldRecords = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM botellon_table WHERE date < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertRecord(final BotellonRecord record,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBotellonRecord.insert(record);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, continuation);
  }

  @Override
  public Object resetData(final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfResetData.acquire();
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfResetData.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public Object cleanOldRecords(final String fifteenDaysAgo,
      final Continuation<? super Unit> continuation) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfCleanOldRecords.acquire();
        int _argIndex = 1;
        if (fifteenDaysAgo == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, fifteenDaysAgo);
        }
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfCleanOldRecords.release(_stmt);
        }
      }
    }, continuation);
  }

  @Override
  public List<BotellonRecord> getAllRecords() {
    final String _sql = "SELECT * FROM botellon_table ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
      final int _cursorIndexOfSold = CursorUtil.getColumnIndexOrThrow(_cursor, "sold");
      final int _cursorIndexOfPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "paid");
      final int _cursorIndexOfPending = CursorUtil.getColumnIndexOrThrow(_cursor, "pending");
      final int _cursorIndexOfPending7500 = CursorUtil.getColumnIndexOrThrow(_cursor, "pending7500");
      final List<BotellonRecord> _result = new ArrayList<BotellonRecord>(_cursor.getCount());
      while(_cursor.moveToNext()) {
        final BotellonRecord _item;
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        final String _tmpDate;
        if (_cursor.isNull(_cursorIndexOfDate)) {
          _tmpDate = null;
        } else {
          _tmpDate = _cursor.getString(_cursorIndexOfDate);
        }
        final int _tmpSold;
        _tmpSold = _cursor.getInt(_cursorIndexOfSold);
        final int _tmpPaid;
        _tmpPaid = _cursor.getInt(_cursorIndexOfPaid);
        final int _tmpPending;
        _tmpPending = _cursor.getInt(_cursorIndexOfPending);
        final int _tmpPending7500;
        _tmpPending7500 = _cursor.getInt(_cursorIndexOfPending7500);
        _item = new BotellonRecord(_tmpId,_tmpDate,_tmpSold,_tmpPaid,_tmpPending,_tmpPending7500);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Object getTodayRecord(final String todayDate,
      final Continuation<? super BotellonRecord> continuation) {
    final String _sql = "SELECT * FROM botellon_table WHERE date = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (todayDate == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, todayDate);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<BotellonRecord>() {
      @Override
      public BotellonRecord call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfSold = CursorUtil.getColumnIndexOrThrow(_cursor, "sold");
          final int _cursorIndexOfPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "paid");
          final int _cursorIndexOfPending = CursorUtil.getColumnIndexOrThrow(_cursor, "pending");
          final int _cursorIndexOfPending7500 = CursorUtil.getColumnIndexOrThrow(_cursor, "pending7500");
          final BotellonRecord _result;
          if(_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final int _tmpSold;
            _tmpSold = _cursor.getInt(_cursorIndexOfSold);
            final int _tmpPaid;
            _tmpPaid = _cursor.getInt(_cursorIndexOfPaid);
            final int _tmpPending;
            _tmpPending = _cursor.getInt(_cursorIndexOfPending);
            final int _tmpPending7500;
            _tmpPending7500 = _cursor.getInt(_cursorIndexOfPending7500);
            _result = new BotellonRecord(_tmpId,_tmpDate,_tmpSold,_tmpPaid,_tmpPending,_tmpPending7500);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, continuation);
  }

  @Override
  public Object upsertTodayRecord(final int sold, final int paid, final int pending,
      final int pending7500, final Continuation<? super Unit> continuation) {
    return BotellonDao.DefaultImpls.upsertTodayRecord(BotellonDao_Impl.this, sold, paid, pending, pending7500, continuation);
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
