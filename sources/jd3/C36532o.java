package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import jc3.C36494c;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSTableSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m122960d2 = {"Ljd3/o;", "", "Ljd3/m;", "egdsTableRowSource", "<init>", "(Ljd3/m;)V", "", "Ljd3/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Ljd3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/m;", "b", "()Ljd3/m;", "Ln0/i1;", "Lw1/a;", "Ln0/i1;", "d", "()Ln0/i1;", "selectionState", "", "e", "isExpanded", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jd3.o */
/* loaded from: classes7.dex */
public final class C36532o {

    /* renamed from: d */
    public static final int f140134d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C36530m egdsTableRowSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> selectionState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isExpanded;

    /* JADX WARN: Multi-variable type inference failed */
    public C36532o() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final List<EGDSTableDataItem> m109153a() {
        ArrayList arrayList = new ArrayList();
        List<Object> listM109150a = this.egdsTableRowSource.m109150a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM109150a, 10));
        int i14 = 0;
        for (Object obj : listM109150a) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            List<EGDSTableHeader> listM109151b = this.egdsTableRowSource.m109151b();
            arrayList2.add(Boolean.valueOf(arrayList.add(new EGDSTableDataItem(((i14 < 0 || i14 > C41063f.m123529p(listM109151b)) ? new EGDSTableHeader("", "") : listM109151b.get(i14)).getHeader(), obj, this))));
            i14 = i15;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C36530m getEgdsTableRowSource() {
        return this.egdsTableRowSource;
    }

    @NotNull
    /* renamed from: c */
    public final List<EGDSTableHeaderItem> m109155c() {
        List<EGDSTableHeader> listM109151b = this.egdsTableRowSource.m109151b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM109151b, 10));
        for (EGDSTableHeader eGDSTableHeader : listM109151b) {
            arrayList.add(new EGDSTableHeaderItem(eGDSTableHeader.getHeader(), eGDSTableHeader.getHeader(), null, 4, null));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC53449i1<EnumC78664a> m109156d() {
        return this.selectionState;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53449i1<Boolean> m109157e() {
        return this.isExpanded;
    }

    public C36532o(@NotNull C36530m egdsTableRowSource) {
        Intrinsics.checkNotNullParameter(egdsTableRowSource, "egdsTableRowSource");
        this.egdsTableRowSource = egdsTableRowSource;
        if (egdsTableRowSource.m109150a().size() != egdsTableRowSource.m109151b().size()) {
            throw new IllegalArgumentException("Number of items in cells and headers should be same.");
        }
        this.selectionState = C36494c.m109051b();
        this.isExpanded = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C36532o(C36530m c36530m, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            c36530m = new C36530m(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this(c36530m);
    }
}
