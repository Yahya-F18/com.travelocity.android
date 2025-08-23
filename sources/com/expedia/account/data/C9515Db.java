package com.expedia.account.data;

/* renamed from: com.expedia.account.data.Db */
/* loaded from: classes3.dex */
public class C9515Db {
    private static final C9515Db sDb = new C9515Db();
    private PartialUser mNewUser = new PartialUser();

    private C9515Db() {
    }

    public static PartialUser getNewUser() {
        return sDb.mNewUser;
    }
}
