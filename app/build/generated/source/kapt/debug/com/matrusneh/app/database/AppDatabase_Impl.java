package com.matrusneh.app.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile KickEventDao _kickEventDao;

  private volatile CheckupDao _checkupDao;

  private volatile NutritionLogDao _nutritionLogDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `kick_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `date` TEXT NOT NULL, `hour` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `checkups` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `scheduledDate` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `notes` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `nutrition_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `ragiEaten` INTEGER NOT NULL, `greensEaten` INTEGER NOT NULL, `pulsesEaten` INTEGER NOT NULL, `milkEaten` INTEGER NOT NULL, `fruitsEaten` INTEGER NOT NULL, `waterGlasses` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aa17bddb6f413a4a17d51763bf5747a2')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `kick_events`");
        db.execSQL("DROP TABLE IF EXISTS `checkups`");
        db.execSQL("DROP TABLE IF EXISTS `nutrition_logs`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsKickEvents = new HashMap<String, TableInfo.Column>(4);
        _columnsKickEvents.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKickEvents.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKickEvents.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsKickEvents.put("hour", new TableInfo.Column("hour", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysKickEvents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesKickEvents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoKickEvents = new TableInfo("kick_events", _columnsKickEvents, _foreignKeysKickEvents, _indicesKickEvents);
        final TableInfo _existingKickEvents = TableInfo.read(db, "kick_events");
        if (!_infoKickEvents.equals(_existingKickEvents)) {
          return new RoomOpenHelper.ValidationResult(false, "kick_events(com.matrusneh.app.model.KickEvent).\n"
                  + " Expected:\n" + _infoKickEvents + "\n"
                  + " Found:\n" + _existingKickEvents);
        }
        final HashMap<String, TableInfo.Column> _columnsCheckups = new HashMap<String, TableInfo.Column>(5);
        _columnsCheckups.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckups.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckups.put("scheduledDate", new TableInfo.Column("scheduledDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckups.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckups.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCheckups = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCheckups = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCheckups = new TableInfo("checkups", _columnsCheckups, _foreignKeysCheckups, _indicesCheckups);
        final TableInfo _existingCheckups = TableInfo.read(db, "checkups");
        if (!_infoCheckups.equals(_existingCheckups)) {
          return new RoomOpenHelper.ValidationResult(false, "checkups(com.matrusneh.app.model.Checkup).\n"
                  + " Expected:\n" + _infoCheckups + "\n"
                  + " Found:\n" + _existingCheckups);
        }
        final HashMap<String, TableInfo.Column> _columnsNutritionLogs = new HashMap<String, TableInfo.Column>(8);
        _columnsNutritionLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("date", new TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("ragiEaten", new TableInfo.Column("ragiEaten", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("greensEaten", new TableInfo.Column("greensEaten", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("pulsesEaten", new TableInfo.Column("pulsesEaten", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("milkEaten", new TableInfo.Column("milkEaten", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("fruitsEaten", new TableInfo.Column("fruitsEaten", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNutritionLogs.put("waterGlasses", new TableInfo.Column("waterGlasses", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNutritionLogs = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNutritionLogs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNutritionLogs = new TableInfo("nutrition_logs", _columnsNutritionLogs, _foreignKeysNutritionLogs, _indicesNutritionLogs);
        final TableInfo _existingNutritionLogs = TableInfo.read(db, "nutrition_logs");
        if (!_infoNutritionLogs.equals(_existingNutritionLogs)) {
          return new RoomOpenHelper.ValidationResult(false, "nutrition_logs(com.matrusneh.app.model.NutritionLog).\n"
                  + " Expected:\n" + _infoNutritionLogs + "\n"
                  + " Found:\n" + _existingNutritionLogs);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "aa17bddb6f413a4a17d51763bf5747a2", "5a04d572a4a9186a987f68573be8fddb");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "kick_events","checkups","nutrition_logs");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `kick_events`");
      _db.execSQL("DELETE FROM `checkups`");
      _db.execSQL("DELETE FROM `nutrition_logs`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(KickEventDao.class, KickEventDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CheckupDao.class, CheckupDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NutritionLogDao.class, NutritionLogDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public KickEventDao kickEventDao() {
    if (_kickEventDao != null) {
      return _kickEventDao;
    } else {
      synchronized(this) {
        if(_kickEventDao == null) {
          _kickEventDao = new KickEventDao_Impl(this);
        }
        return _kickEventDao;
      }
    }
  }

  @Override
  public CheckupDao checkupDao() {
    if (_checkupDao != null) {
      return _checkupDao;
    } else {
      synchronized(this) {
        if(_checkupDao == null) {
          _checkupDao = new CheckupDao_Impl(this);
        }
        return _checkupDao;
      }
    }
  }

  @Override
  public NutritionLogDao nutritionLogDao() {
    if (_nutritionLogDao != null) {
      return _nutritionLogDao;
    } else {
      synchronized(this) {
        if(_nutritionLogDao == null) {
          _nutritionLogDao = new NutritionLogDao_Impl(this);
        }
        return _nutritionLogDao;
      }
    }
  }
}
