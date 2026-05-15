package com.matrusneh.app.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.matrusneh.app.model.NutritionLog;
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
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@SuppressWarnings({"unchecked", "deprecation"})
public final class NutritionLogDao_Impl implements NutritionLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<NutritionLog> __insertionAdapterOfNutritionLog;

  public NutritionLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfNutritionLog = new EntityInsertionAdapter<NutritionLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `nutrition_logs` (`id`,`date`,`ragiEaten`,`greensEaten`,`pulsesEaten`,`milkEaten`,`fruitsEaten`,`waterGlasses`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NutritionLog entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getDate() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getDate());
        }
        final int _tmp = entity.getRagiEaten() ? 1 : 0;
        statement.bindLong(3, _tmp);
        final int _tmp_1 = entity.getGreensEaten() ? 1 : 0;
        statement.bindLong(4, _tmp_1);
        final int _tmp_2 = entity.getPulsesEaten() ? 1 : 0;
        statement.bindLong(5, _tmp_2);
        final int _tmp_3 = entity.getMilkEaten() ? 1 : 0;
        statement.bindLong(6, _tmp_3);
        final int _tmp_4 = entity.getFruitsEaten() ? 1 : 0;
        statement.bindLong(7, _tmp_4);
        statement.bindLong(8, entity.getWaterGlasses());
      }
    };
  }

  @Override
  public Object insertOrUpdate(final NutritionLog log,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfNutritionLog.insert(log);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLogForDate(final String date,
      final Continuation<? super NutritionLog> $completion) {
    final String _sql = "SELECT * FROM nutrition_logs WHERE date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (date == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, date);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<NutritionLog>() {
      @Override
      @Nullable
      public NutritionLog call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfRagiEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "ragiEaten");
          final int _cursorIndexOfGreensEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "greensEaten");
          final int _cursorIndexOfPulsesEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "pulsesEaten");
          final int _cursorIndexOfMilkEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "milkEaten");
          final int _cursorIndexOfFruitsEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "fruitsEaten");
          final int _cursorIndexOfWaterGlasses = CursorUtil.getColumnIndexOrThrow(_cursor, "waterGlasses");
          final NutritionLog _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final boolean _tmpRagiEaten;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfRagiEaten);
            _tmpRagiEaten = _tmp != 0;
            final boolean _tmpGreensEaten;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfGreensEaten);
            _tmpGreensEaten = _tmp_1 != 0;
            final boolean _tmpPulsesEaten;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfPulsesEaten);
            _tmpPulsesEaten = _tmp_2 != 0;
            final boolean _tmpMilkEaten;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfMilkEaten);
            _tmpMilkEaten = _tmp_3 != 0;
            final boolean _tmpFruitsEaten;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfFruitsEaten);
            _tmpFruitsEaten = _tmp_4 != 0;
            final int _tmpWaterGlasses;
            _tmpWaterGlasses = _cursor.getInt(_cursorIndexOfWaterGlasses);
            _result = new NutritionLog(_tmpId,_tmpDate,_tmpRagiEaten,_tmpGreensEaten,_tmpPulsesEaten,_tmpMilkEaten,_tmpFruitsEaten,_tmpWaterGlasses);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<NutritionLog>> getAllLogs() {
    final String _sql = "SELECT * FROM nutrition_logs ORDER BY date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"nutrition_logs"}, false, new Callable<List<NutritionLog>>() {
      @Override
      @Nullable
      public List<NutritionLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfRagiEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "ragiEaten");
          final int _cursorIndexOfGreensEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "greensEaten");
          final int _cursorIndexOfPulsesEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "pulsesEaten");
          final int _cursorIndexOfMilkEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "milkEaten");
          final int _cursorIndexOfFruitsEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "fruitsEaten");
          final int _cursorIndexOfWaterGlasses = CursorUtil.getColumnIndexOrThrow(_cursor, "waterGlasses");
          final List<NutritionLog> _result = new ArrayList<NutritionLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NutritionLog _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final boolean _tmpRagiEaten;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfRagiEaten);
            _tmpRagiEaten = _tmp != 0;
            final boolean _tmpGreensEaten;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfGreensEaten);
            _tmpGreensEaten = _tmp_1 != 0;
            final boolean _tmpPulsesEaten;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfPulsesEaten);
            _tmpPulsesEaten = _tmp_2 != 0;
            final boolean _tmpMilkEaten;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfMilkEaten);
            _tmpMilkEaten = _tmp_3 != 0;
            final boolean _tmpFruitsEaten;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfFruitsEaten);
            _tmpFruitsEaten = _tmp_4 != 0;
            final int _tmpWaterGlasses;
            _tmpWaterGlasses = _cursor.getInt(_cursorIndexOfWaterGlasses);
            _item = new NutritionLog(_tmpId,_tmpDate,_tmpRagiEaten,_tmpGreensEaten,_tmpPulsesEaten,_tmpMilkEaten,_tmpFruitsEaten,_tmpWaterGlasses);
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
  public LiveData<NutritionLog> getLogForDateLive(final String date) {
    final String _sql = "SELECT * FROM nutrition_logs WHERE date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (date == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, date);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"nutrition_logs"}, false, new Callable<NutritionLog>() {
      @Override
      @Nullable
      public NutritionLog call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfRagiEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "ragiEaten");
          final int _cursorIndexOfGreensEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "greensEaten");
          final int _cursorIndexOfPulsesEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "pulsesEaten");
          final int _cursorIndexOfMilkEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "milkEaten");
          final int _cursorIndexOfFruitsEaten = CursorUtil.getColumnIndexOrThrow(_cursor, "fruitsEaten");
          final int _cursorIndexOfWaterGlasses = CursorUtil.getColumnIndexOrThrow(_cursor, "waterGlasses");
          final NutritionLog _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDate;
            if (_cursor.isNull(_cursorIndexOfDate)) {
              _tmpDate = null;
            } else {
              _tmpDate = _cursor.getString(_cursorIndexOfDate);
            }
            final boolean _tmpRagiEaten;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfRagiEaten);
            _tmpRagiEaten = _tmp != 0;
            final boolean _tmpGreensEaten;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfGreensEaten);
            _tmpGreensEaten = _tmp_1 != 0;
            final boolean _tmpPulsesEaten;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfPulsesEaten);
            _tmpPulsesEaten = _tmp_2 != 0;
            final boolean _tmpMilkEaten;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfMilkEaten);
            _tmpMilkEaten = _tmp_3 != 0;
            final boolean _tmpFruitsEaten;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfFruitsEaten);
            _tmpFruitsEaten = _tmp_4 != 0;
            final int _tmpWaterGlasses;
            _tmpWaterGlasses = _cursor.getInt(_cursorIndexOfWaterGlasses);
            _result = new NutritionLog(_tmpId,_tmpDate,_tmpRagiEaten,_tmpGreensEaten,_tmpPulsesEaten,_tmpMilkEaten,_tmpFruitsEaten,_tmpWaterGlasses);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
