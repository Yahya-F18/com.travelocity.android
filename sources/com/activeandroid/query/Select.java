package com.activeandroid.query;

import android.text.TextUtils;
import com.activeandroid.Model;

/* loaded from: classes12.dex */
public final class Select implements Sqlable {
    private String[] mColumns;
    private boolean mDistinct = false;
    private boolean mAll = false;

    public static class Column {
        String alias;
        String name;

        public Column(String str, String str2) {
            this.name = str;
            this.alias = str2;
        }
    }

    public Select() {
    }

    public Select all() {
        this.mDistinct = false;
        this.mAll = true;
        return this;
    }

    public Select distinct() {
        this.mDistinct = true;
        this.mAll = false;
        return this;
    }

    public From from(Class<? extends Model> cls) {
        return new From(cls, this);
    }

    @Override // com.activeandroid.query.Sqlable
    public String toSql() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("SELECT ");
        if (this.mDistinct) {
            sb4.append("DISTINCT ");
        } else if (this.mAll) {
            sb4.append("ALL ");
        }
        String[] strArr = this.mColumns;
        if (strArr == null || strArr.length <= 0) {
            sb4.append("* ");
        } else {
            sb4.append(TextUtils.join(", ", this.mColumns) + " ");
        }
        return sb4.toString();
    }

    public Select(String... strArr) {
        this.mColumns = strArr;
    }

    public Select(Column... columnArr) {
        int length = columnArr.length;
        this.mColumns = new String[length];
        for (int i14 = 0; i14 < length; i14++) {
            this.mColumns[i14] = columnArr[i14].name + " AS " + columnArr[i14].alias;
        }
    }
}
