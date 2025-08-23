package pa;

import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.Error;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;

/* compiled from: ResponseParser.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\b*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lqa/f;", "Lma/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;)Lma/h0;", "", "", "e", "(Lqa/f;)Ljava/util/List;", "Lma/h0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "(Lqa/f;)Lma/h0$b;", "d", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pa.b */
/* loaded from: classes12.dex */
public final class C59785b {

    /* compiled from: ResponseParser.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pa.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f237562a;

        static {
            int[] iArr = new int[InterfaceC62144f.a.values().length];
            try {
                iArr[InterfaceC62144f.a.f247137j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC62144f.a.f247138k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f237562a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final ma.Error m186926a(qa.InterfaceC62144f r9) throws java.io.IOException {
        /*
            r9.beginObject()
            java.lang.String r0 = ""
            r1 = 0
            r3 = r0
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
        Lb:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L70
            java.lang.String r2 = r9.nextName()
            int r8 = r2.hashCode()
            switch(r8) {
                case -1809421292: goto L4b;
                case -1197189282: goto L3d;
                case 3433509: goto L2f;
                case 954925063: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L53
        L1d:
            java.lang.String r8 = "message"
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L53
            java.lang.String r2 = r9.nextString()
            if (r2 != 0) goto L2d
            r3 = r0
            goto Lb
        L2d:
            r3 = r2
            goto Lb
        L2f:
            java.lang.String r8 = "path"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L38
            goto L53
        L38:
            java.util.List r5 = m186930e(r9)
            goto Lb
        L3d:
            java.lang.String r8 = "locations"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L46
            goto L53
        L46:
            java.util.List r4 = m186928c(r9)
            goto Lb
        L4b:
            java.lang.String r8 = "extensions"
            boolean r8 = r2.equals(r8)
            if (r8 != 0) goto L62
        L53:
            if (r7 != 0) goto L5a
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
        L5a:
            java.lang.Object r8 = qa.C62139a.m193572d(r9)
            r7.put(r2, r8)
            goto Lb
        L62:
            java.lang.Object r2 = qa.C62139a.m193572d(r9)
            boolean r6 = r2 instanceof java.util.Map
            if (r6 == 0) goto L6e
            java.util.Map r2 = (java.util.Map) r2
            r6 = r2
            goto Lb
        L6e:
            r6 = r1
            goto Lb
        L70:
            r9.endObject()
            ma.h0 r2 = new ma.h0
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pa.C59785b.m186926a(qa.f):ma.h0");
    }

    /* renamed from: b */
    public static final Error.Location m186927b(InterfaceC62144f interfaceC62144f) throws IOException {
        interfaceC62144f.beginObject();
        int iNextInt = -1;
        int iNextInt2 = -1;
        while (interfaceC62144f.hasNext()) {
            String strNextName = interfaceC62144f.nextName();
            if (Intrinsics.m123810e(strNextName, "line")) {
                iNextInt = interfaceC62144f.nextInt();
            } else if (Intrinsics.m123810e(strNextName, LayoutFlexConstants.DIR_VERTICAL)) {
                iNextInt2 = interfaceC62144f.nextInt();
            } else {
                interfaceC62144f.skipValue();
            }
        }
        interfaceC62144f.endObject();
        return new Error.Location(iNextInt, iNextInt2);
    }

    /* renamed from: c */
    public static final List<Error.Location> m186928c(InterfaceC62144f interfaceC62144f) throws IOException {
        if (interfaceC62144f.getPeekedToken() == InterfaceC62144f.a.f247140m) {
            return (List) interfaceC62144f.nextNull();
        }
        ArrayList arrayList = new ArrayList();
        interfaceC62144f.beginArray();
        while (interfaceC62144f.hasNext()) {
            arrayList.add(m186927b(interfaceC62144f));
        }
        interfaceC62144f.endArray();
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public static final List<Error> m186929d(@NotNull InterfaceC62144f interfaceC62144f) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC62144f, "<this>");
        if (interfaceC62144f.getPeekedToken() == InterfaceC62144f.a.f247140m) {
            interfaceC62144f.nextNull();
            return C41063f.m123527n();
        }
        interfaceC62144f.beginArray();
        ArrayList arrayList = new ArrayList();
        while (interfaceC62144f.hasNext()) {
            arrayList.add(m186926a(interfaceC62144f));
        }
        interfaceC62144f.endArray();
        return arrayList;
    }

    /* renamed from: e */
    public static final List<Object> m186930e(InterfaceC62144f interfaceC62144f) throws IOException {
        if (interfaceC62144f.getPeekedToken() == InterfaceC62144f.a.f247140m) {
            return (List) interfaceC62144f.nextNull();
        }
        ArrayList arrayList = new ArrayList();
        interfaceC62144f.beginArray();
        while (interfaceC62144f.hasNext()) {
            int i14 = a.f237562a[interfaceC62144f.getPeekedToken().ordinal()];
            if (i14 == 1 || i14 == 2) {
                arrayList.add(Integer.valueOf(interfaceC62144f.nextInt()));
            } else {
                String strNextString = interfaceC62144f.nextString();
                Intrinsics.m123812g(strNextString);
                arrayList.add(strNextString);
            }
        }
        interfaceC62144f.endArray();
        return arrayList;
    }
}
