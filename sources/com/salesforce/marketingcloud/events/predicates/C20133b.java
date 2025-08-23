package com.salesforce.marketingcloud.events.predicates;

import android.annotation.SuppressLint;
import com.salesforce.marketingcloud.events.C20129g;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.events.predicates.b */
/* loaded from: classes11.dex */
public class C20133b extends AbstractC20139h<Boolean> {

    /* renamed from: com.salesforce.marketingcloud.events.predicates.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f68648a;

        static {
            int[] iArr = new int[C20129g.a.values().length];
            f68648a = iArr;
            try {
                iArr[C20129g.a.f68625a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68648a[C20129g.a.f68626b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C20133b(Object obj, C20129g.a aVar, Object obj2) {
        super(obj, aVar, obj2);
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean mo57909a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (InterfaceC20301b.a.f69438p.equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(str)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[RETURN] */
    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20139h
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo57910a(java.lang.Boolean r4, @androidx.annotation.NonNull com.salesforce.marketingcloud.events.C20129g.a r5, java.lang.Boolean r6) throws java.lang.UnsupportedOperationException {
        /*
            r3 = this;
            r3 = 0
            if (r4 == 0) goto L2b
            if (r6 == 0) goto L2b
            int[] r0 = com.salesforce.marketingcloud.events.predicates.C20133b.a.f68648a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L28
            r2 = 2
            if (r0 != r2) goto L16
            if (r4 == r6) goto L2b
            goto L2a
        L16:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.util.Locale r4 = java.util.Locale.ENGLISH
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "Operator %s not supported for Boolean data types."
            java.lang.String r4 = java.lang.String.format(r4, r6, r5)
            r3.<init>(r4)
            throw r3
        L28:
            if (r4 != r6) goto L2b
        L2a:
            return r1
        L2b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.events.predicates.C20133b.mo57910a(java.lang.Boolean, com.salesforce.marketingcloud.events.g$a, java.lang.Boolean):boolean");
    }
}
