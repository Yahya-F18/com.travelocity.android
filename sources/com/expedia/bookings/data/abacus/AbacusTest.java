package com.expedia.bookings.data.abacus;

/* loaded from: classes4.dex */
public class AbacusTest {

    /* renamed from: id */
    public int f48281id;
    public int instanceId;
    public int value;

    public AbacusTest copyForDebug() {
        AbacusTest abacusTest = new AbacusTest();
        abacusTest.f48281id = this.f48281id;
        abacusTest.value = AbacusVariant.DEBUG.getValue();
        abacusTest.instanceId = this.instanceId;
        return abacusTest;
    }

    public int getBucketVariate() {
        return this.value;
    }

    public boolean isUserInBucket() {
        int i14 = this.value;
        return (i14 == 0 || i14 == AbacusVariant.DEBUG.getValue()) ? false : true;
    }
}
