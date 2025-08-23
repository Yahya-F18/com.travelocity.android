package com.activeandroid.query;

import android.text.TextUtils;
import com.activeandroid.Cache;
import com.activeandroid.Model;

/* loaded from: classes12.dex */
public final class Join implements Sqlable {
    private String mAlias;
    private From mFrom;
    private JoinType mJoinType;
    private String mOn;
    private Class<? extends Model> mType;
    private String[] mUsing;

    public enum JoinType {
        LEFT,
        OUTER,
        INNER,
        CROSS
    }

    public Join(From from, Class<? extends Model> cls, JoinType joinType) {
        this.mFrom = from;
        this.mType = cls;
        this.mJoinType = joinType;
    }

    /* renamed from: as */
    public Join m34661as(String str) {
        this.mAlias = str;
        return this;
    }

    /* renamed from: on */
    public From m34662on(String str) {
        this.mOn = str;
        return this.mFrom;
    }

    @Override // com.activeandroid.query.Sqlable
    public String toSql() {
        StringBuilder sb4 = new StringBuilder();
        JoinType joinType = this.mJoinType;
        if (joinType != null) {
            sb4.append(joinType.toString());
            sb4.append(" ");
        }
        sb4.append("JOIN ");
        sb4.append(Cache.getTableName(this.mType));
        sb4.append(" ");
        if (this.mAlias != null) {
            sb4.append("AS ");
            sb4.append(this.mAlias);
            sb4.append(" ");
        }
        if (this.mOn != null) {
            sb4.append("ON ");
            sb4.append(this.mOn);
            sb4.append(" ");
        } else if (this.mUsing != null) {
            sb4.append("USING (");
            sb4.append(TextUtils.join(", ", this.mUsing));
            sb4.append(") ");
        }
        return sb4.toString();
    }

    public From using(String... strArr) {
        this.mUsing = strArr;
        return this.mFrom;
    }

    /* renamed from: on */
    public From m34663on(String str, Object... objArr) {
        this.mOn = str;
        this.mFrom.addArguments(objArr);
        return this.mFrom;
    }
}
