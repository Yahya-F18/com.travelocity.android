package com.activeandroid.query;

import com.activeandroid.util.SQLiteUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes12.dex */
public final class Set implements Sqlable {
    private String mSet;
    private Update mUpdate;
    private String mWhere;
    private List<Object> mSetArguments = new ArrayList();
    private List<Object> mWhereArguments = new ArrayList();

    public Set(Update update, String str) {
        this.mUpdate = update;
        this.mSet = str;
    }

    public void execute() {
        SQLiteUtils.execSql(toSql(), getArguments());
    }

    public String[] getArguments() {
        int size = this.mSetArguments.size();
        int size2 = this.mWhereArguments.size();
        String[] strArr = new String[size + size2];
        for (int i14 = 0; i14 < size; i14++) {
            strArr[i14] = this.mSetArguments.get(i14).toString();
        }
        for (int i15 = 0; i15 < size2; i15++) {
            strArr[i15 + size] = this.mWhereArguments.get(i15).toString();
        }
        return strArr;
    }

    @Override // com.activeandroid.query.Sqlable
    public String toSql() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.mUpdate.toSql());
        sb4.append("SET ");
        sb4.append(this.mSet);
        sb4.append(" ");
        if (this.mWhere != null) {
            sb4.append("WHERE ");
            sb4.append(this.mWhere);
            sb4.append(" ");
        }
        return sb4.toString();
    }

    public Set where(String str) {
        this.mWhere = str;
        this.mWhereArguments.clear();
        return this;
    }

    public Set where(String str, Object... objArr) {
        this.mWhere = str;
        this.mWhereArguments.clear();
        this.mWhereArguments.addAll(Arrays.asList(objArr));
        return this;
    }

    public Set(Update update, String str, Object... objArr) {
        this.mUpdate = update;
        this.mSet = str;
        this.mSetArguments.addAll(Arrays.asList(objArr));
    }
}
