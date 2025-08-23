package com.activeandroid.query;

import android.text.TextUtils;
import com.activeandroid.Cache;
import com.activeandroid.Model;
import com.activeandroid.content.ContentProvider;
import com.activeandroid.query.Join;
import com.activeandroid.util.Log;
import com.activeandroid.util.SQLiteUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class From implements Sqlable {
    private String mAlias;
    private String mGroupBy;
    private String mHaving;
    private List<Join> mJoins;
    private String mLimit;
    private String mOffset;
    private String mOrderBy;
    private Sqlable mQueryBase;
    private Class<? extends Model> mType;
    private final StringBuilder mWhere = new StringBuilder();
    private List<Object> mArguments = new ArrayList();

    public From(Class<? extends Model> cls, Sqlable sqlable) {
        this.mType = cls;
        this.mJoins = new ArrayList();
        this.mQueryBase = sqlable;
        this.mJoins = new ArrayList();
    }

    private void addFrom(StringBuilder sb4) {
        sb4.append("FROM ");
        sb4.append(Cache.getTableName(this.mType));
        sb4.append(" ");
        if (this.mAlias != null) {
            sb4.append("AS ");
            sb4.append(this.mAlias);
            sb4.append(" ");
        }
    }

    private void addGroupBy(StringBuilder sb4) {
        if (this.mGroupBy != null) {
            sb4.append("GROUP BY ");
            sb4.append(this.mGroupBy);
            sb4.append(" ");
        }
    }

    private void addHaving(StringBuilder sb4) {
        if (this.mHaving != null) {
            sb4.append("HAVING ");
            sb4.append(this.mHaving);
            sb4.append(" ");
        }
    }

    private void addJoins(StringBuilder sb4) {
        Iterator<Join> it = this.mJoins.iterator();
        while (it.hasNext()) {
            sb4.append(it.next().toSql());
        }
    }

    private void addLimit(StringBuilder sb4) {
        if (this.mLimit != null) {
            sb4.append("LIMIT ");
            sb4.append(this.mLimit);
            sb4.append(" ");
        }
    }

    private void addOffset(StringBuilder sb4) {
        if (this.mOffset != null) {
            sb4.append("OFFSET ");
            sb4.append(this.mOffset);
            sb4.append(" ");
        }
    }

    private void addOrderBy(StringBuilder sb4) {
        if (this.mOrderBy != null) {
            sb4.append("ORDER BY ");
            sb4.append(this.mOrderBy);
            sb4.append(" ");
        }
    }

    private void addWhere(StringBuilder sb4) {
        if (this.mWhere.length() > 0) {
            sb4.append("WHERE ");
            sb4.append((CharSequence) this.mWhere);
            sb4.append(" ");
        }
    }

    private String sqlString(StringBuilder sb4) {
        String strTrim = sb4.toString().trim();
        if (Log.isEnabled()) {
            Log.m34677v(strTrim + " " + TextUtils.join(",", getArguments()));
        }
        return strTrim;
    }

    public void addArguments(Object[] objArr) {
        for (Object objValueOf : objArr) {
            if (objValueOf.getClass() == Boolean.TYPE || objValueOf.getClass() == Boolean.class) {
                objValueOf = Integer.valueOf(objValueOf.equals(Boolean.TRUE) ? 1 : 0);
            }
            this.mArguments.add(objValueOf);
        }
    }

    public From and(String str) {
        return where(str);
    }

    /* renamed from: as */
    public From m34658as(String str) {
        this.mAlias = str;
        return this;
    }

    public int count() {
        return SQLiteUtils.intQuery(toCountSql(), getArguments());
    }

    public Join crossJoin(Class<? extends Model> cls) {
        Join join = new Join(this, cls, Join.JoinType.CROSS);
        this.mJoins.add(join);
        return join;
    }

    public <T extends Model> List<T> execute() {
        if (this.mQueryBase instanceof Select) {
            return SQLiteUtils.rawQuery(this.mType, toSql(), getArguments());
        }
        SQLiteUtils.execSql(toSql(), getArguments());
        Cache.getContext().getContentResolver().notifyChange(ContentProvider.createUri(this.mType, null), null);
        return null;
    }

    public <T extends Model> T executeSingle() {
        if (this.mQueryBase instanceof Select) {
            limit(1);
            return (T) SQLiteUtils.rawQuerySingle(this.mType, toSql(), getArguments());
        }
        limit(1);
        SQLiteUtils.rawQuerySingle(this.mType, toSql(), getArguments()).delete();
        return null;
    }

    public boolean exists() {
        return SQLiteUtils.intQuery(toExistsSql(), getArguments()) != 0;
    }

    public String[] getArguments() {
        int size = this.mArguments.size();
        String[] strArr = new String[size];
        for (int i14 = 0; i14 < size; i14++) {
            strArr[i14] = this.mArguments.get(i14).toString();
        }
        return strArr;
    }

    public From groupBy(String str) {
        this.mGroupBy = str;
        return this;
    }

    public From having(String str) {
        this.mHaving = str;
        return this;
    }

    public Join innerJoin(Class<? extends Model> cls) {
        Join join = new Join(this, cls, Join.JoinType.INNER);
        this.mJoins.add(join);
        return join;
    }

    public Join join(Class<? extends Model> cls) {
        Join join = new Join(this, cls, null);
        this.mJoins.add(join);
        return join;
    }

    public Join leftJoin(Class<? extends Model> cls) {
        Join join = new Join(this, cls, Join.JoinType.LEFT);
        this.mJoins.add(join);
        return join;
    }

    public From limit(int i14) {
        return limit(String.valueOf(i14));
    }

    public From offset(int i14) {
        return offset(String.valueOf(i14));
    }

    /* renamed from: or */
    public From m34659or(String str) {
        if (this.mWhere.length() > 0) {
            this.mWhere.append(" OR ");
        }
        this.mWhere.append(str);
        return this;
    }

    public From orderBy(String str) {
        this.mOrderBy = str;
        return this;
    }

    public Join outerJoin(Class<? extends Model> cls) {
        Join join = new Join(this, cls, Join.JoinType.OUTER);
        this.mJoins.add(join);
        return join;
    }

    public String toCountSql() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("SELECT COUNT(*) ");
        addFrom(sb4);
        addJoins(sb4);
        addWhere(sb4);
        addGroupBy(sb4);
        addHaving(sb4);
        addLimit(sb4);
        addOffset(sb4);
        return sqlString(sb4);
    }

    public String toExistsSql() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("SELECT EXISTS(SELECT 1 ");
        addFrom(sb4);
        addJoins(sb4);
        addWhere(sb4);
        addGroupBy(sb4);
        addHaving(sb4);
        addLimit(sb4);
        addOffset(sb4);
        sb4.append(")");
        return sqlString(sb4);
    }

    @Override // com.activeandroid.query.Sqlable
    public String toSql() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.mQueryBase.toSql());
        addFrom(sb4);
        addJoins(sb4);
        addWhere(sb4);
        addGroupBy(sb4);
        addHaving(sb4);
        addOrderBy(sb4);
        addLimit(sb4);
        addOffset(sb4);
        return sqlString(sb4);
    }

    public From where(String str) {
        if (this.mWhere.length() > 0) {
            this.mWhere.append(" AND ");
        }
        this.mWhere.append(str);
        return this;
    }

    public From and(String str, Object... objArr) {
        return where(str, objArr);
    }

    public From limit(String str) {
        this.mLimit = str;
        return this;
    }

    public From offset(String str) {
        this.mOffset = str;
        return this;
    }

    /* renamed from: or */
    public From m34660or(String str, Object... objArr) {
        m34659or(str).addArguments(objArr);
        return this;
    }

    public From where(String str, Object... objArr) {
        where(str).addArguments(objArr);
        return this;
    }
}
