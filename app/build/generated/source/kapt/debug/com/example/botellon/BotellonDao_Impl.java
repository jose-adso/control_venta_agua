package com.example.botellon;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import io.reactivex.Completable;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.lang.Void;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@SuppressWarnings({"unchecked", "deprecation"})
public final class BotellonDao_Impl implements BotellonDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BotellonRecord> __insertionAdapterOfBotellonRecord;

  public BotellonDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBotellonRecord = new EntityInsertionAdapter<BotellonRecord>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `botellon_table` (`id`,`date`,`sold`,`paid`,`pending`) VALUES (nullif(?, 0),?,?,?,?)";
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
      }
    };
  }

  @Override
  public Object insertRecord(final BotellonRecord record,
      final Continuation<? super Unit> $completion) {
    return Completable.fromCallable(new Callable<Void>() {
      @Override
      public Void call() throws Exception {
      }
    });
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
        _item = new BotellonRecord(_tmpId,_tmpDate,_tmpSold,_tmpPaid,_tmpPending);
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
      final Continuation<? super BotellonRecord> $completion) {
    final String _sql = "SELECT * FROM botellon_table WHERE date = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (todayDate == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, todayDate);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final Object _result;
      if(_cursor.moveToFirst()) {
        _result = new Object();
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Object resetData(final Continuation<? super Unit> $completion) {
    return Completable.fromCallable(new Callable<Void>() {
      @Override
      public Void call() throws Exception {
        final String _sql = "DELETE FROM botellon_table";
        final SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
        int _argIndex = 1;
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return null;
        } finally {
          __db.endTransaction();
        }
      }
    });
  }

  @Override
  public Object cleanOldRecords(final String fifteenDaysAgo,
      final Continuation<? super Unit> $completion) {
    return Completable.fromCallable(new Callable<Void>() {
      @Override
      public Void call() throws Exception {
        final String _sql = "DELETE FROM botellon_table WHERE date < ?";
        final SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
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
          return null;
        } finally {
          __db.endTransaction();
        }
      }
    });
  }

  @Override
  public Object upsertTodayRecord(final int sold, final int paid, final int pending,
      final Continuation<? super Unit> $completion) {
    return BotellonDao.DefaultImpls.upsertTodayRecord(BotellonDao_Impl.this, sold, paid, pending, $completion);
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
