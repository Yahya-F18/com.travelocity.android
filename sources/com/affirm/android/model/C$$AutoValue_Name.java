package com.affirm.android.model;

import com.affirm.android.model.Name;

/* renamed from: com.affirm.android.model.$$AutoValue_Name, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_Name extends Name {
    private final String full;

    /* compiled from: $$AutoValue_Name.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_Name$Builder */
    public static class Builder extends Name.Builder {
        private String full;

        @Override // com.affirm.android.model.Name.Builder
        public Name build() {
            String str = "";
            if (this.full == null) {
                str = " full";
            }
            if (str.isEmpty()) {
                return new AutoValue_Name(this.full);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.Name.Builder
        public Name.Builder setFull(String str) {
            if (str == null) {
                throw new NullPointerException("Null full");
            }
            this.full = str;
            return this;
        }
    }

    public C$$AutoValue_Name(String str) {
        if (str == null) {
            throw new NullPointerException("Null full");
        }
        this.full = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Name) {
            return this.full.equals(((Name) obj).full());
        }
        return false;
    }

    @Override // com.affirm.android.model.Name
    public String full() {
        return this.full;
    }

    public int hashCode() {
        return this.full.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Name{full=" + this.full + "}";
    }
}
