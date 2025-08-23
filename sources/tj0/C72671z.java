package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u00020\u00062\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u001d*\u00020\u00042\u0006\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020\u001d*\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u001fJ\u0013\u0010$\u001a\u00020\u001d*\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0013\u0010%\u001a\u00020\u001d*\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u001f¨\u0006&"}, m122960d2 = {"Ltj0/z;", "", "<init>", "()V", "", "viewName", "Ltj0/k;", "l", "(Ljava/lang/String;)Ltj0/k;", "", "Ltj0/x$a;", C20314k.a.f69536h, "h", "(Ljava/util/Map;)Ltj0/k;", "componentId", "k", "", "screenOccupiedPercentage", "m", "(I)Ltj0/k;", "attributeType", "attributeName", "i", "(Ltj0/x$a;Ljava/lang/String;)Ltj0/k;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "maxLength", "", "b", "(Ljava/lang/String;I)Ljava/util/List;", "", "e", "(Ljava/lang/String;)Z", "length", PhoneLaunchActivity.TAG, "(Ljava/lang/String;I)Z", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tj0.z */
/* loaded from: classes17.dex */
public final class C72671z {

    /* renamed from: a */
    @NotNull
    public static final C72671z f293482a = new C72671z();

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final tj0.C72655k m228919h(java.util.Map<tj0.InterfaceC72669x.a, ? extends java.util.Map<java.lang.String, ? extends java.lang.Object>> r9) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r9 == 0) goto L8a
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            int r2 = r9.size()
            int r2 = kotlin.collections.C41076s.m123583e(r2)
            r1.<init>(r2)
            java.util.Set r9 = r9.entrySet()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L1e:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r9.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r4 = r2.getKey()
            tj0.x$a r4 = (tj0.InterfaceC72669x.a) r4
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L47:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L80
            java.lang.Object r6 = r2.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            tj0.z r7 = tj0.C72671z.f293482a
            java.lang.Object r8 = r6.getKey()
            java.lang.String r8 = (java.lang.String) r8
            tj0.k r7 = r7.m228930i(r4, r8)
            boolean r8 = r7.getIsValid()
            if (r8 != 0) goto L6e
            java.util.List r8 = r7.m228897a()
            java.util.Collection r8 = (java.util.Collection) r8
            r0.addAll(r8)
        L6e:
            boolean r7 = r7.getIsValid()
            if (r7 == 0) goto L47
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r5.put(r7, r6)
            goto L47
        L80:
            r1.put(r3, r5)
            goto L1e
        L84:
            java.util.Map r9 = kotlin.collections.C41077t.m123604x(r1)
            if (r9 != 0) goto L8d
        L8a:
            kotlin.collections.C41077t.m123590j()
        L8d:
            tj0.k r9 = new tj0.k
            r1 = 1
            r9.<init>(r1, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: tj0.C72671z.m228919h(java.util.Map):tj0.k");
    }

    /* renamed from: j */
    public static final String m228920j(InterfaceC72669x.a aVar, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "[" + aVar + "] " + it;
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final C72655k m228921k(@NotNull String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        List<String> listM228924b = f293482a.m228924b(componentId, 50);
        return new C72655k(listM228924b.isEmpty(), listM228924b);
    }

    @JvmStatic
    @NotNull
    /* renamed from: l */
    public static final C72655k m228922l(@NotNull String viewName) {
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        List<String> listM228924b = f293482a.m228924b(viewName, 50);
        return new C72655k(listM228924b.isEmpty(), listM228924b);
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final C72655k m228923m(int screenOccupiedPercentage) {
        ArrayList arrayList = new ArrayList();
        if (screenOccupiedPercentage > 100) {
            arrayList.add("Screen occupied percentage value '" + screenOccupiedPercentage + "' is greater than 100");
        }
        if (screenOccupiedPercentage < 0) {
            arrayList.add("Screen occupied percentage value '" + screenOccupiedPercentage + "' is less than 0");
        }
        return new C72655k(true, arrayList);
    }

    /* renamed from: b */
    public final List<String> m228924b(String identifier, int maxLength) {
        ArrayList arrayList = new ArrayList();
        if (m228927e(identifier)) {
            arrayList.add("Identifier '" + identifier + "' has leading or trailing whitespace");
        }
        if (m228928f(identifier, maxLength)) {
            arrayList.add("Identifier '" + identifier + "' is too long");
        }
        if (m228929g(identifier)) {
            arrayList.add("Identifier '" + identifier + "' starts with an underscore");
        }
        return arrayList;
    }

    /* renamed from: c */
    public final boolean m228925c(String str) {
        return StringsKt.m130301U(str, " ", false, 2, null);
    }

    /* renamed from: d */
    public final boolean m228926d(String str) {
        return !new Regex("[a-zA-Z_]+").m130253h(str);
    }

    /* renamed from: e */
    public final boolean m228927e(String str) {
        return !Intrinsics.m123810e(StringsKt.m130352t1(str).toString(), str);
    }

    /* renamed from: f */
    public final boolean m228928f(String str, int i14) {
        return str.length() > i14;
    }

    /* renamed from: g */
    public final boolean m228929g(String str) {
        return C41405k.m130413P(str, "_", false, 2, null);
    }

    /* renamed from: i */
    public final C72655k m228930i(final InterfaceC72669x.a attributeType, String attributeName) {
        List<String> listM228924b = m228924b(attributeName, 32);
        if (m228925c(attributeName)) {
            listM228924b.add("Identifier '" + attributeName + "' contains spaces");
        }
        if (m228926d(attributeName)) {
            listM228924b.add("Identifier '" + attributeName + "' contains invalid characters");
        }
        listM228924b.replaceAll(new UnaryOperator() { // from class: tj0.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C72671z.m228920j(attributeType, (String) obj);
            }
        });
        return new C72655k(listM228924b.isEmpty(), listM228924b);
    }
}
