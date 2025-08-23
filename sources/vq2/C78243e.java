package vq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd3.C36530m;
import jd3.C36532o;
import jd3.EGDSTableHeader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.e02;
import org.jetbrains.annotations.NotNull;
import re.CompareSectionFragment;

/* compiled from: CompareDataSourceProducer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R+\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0011j\b\u0012\u0004\u0012\u00020\f`\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0011j\b\u0012\u0004\u0012\u00020\u0018`\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Lvq2/e;", "", "Lre/wi;", "compareSectionFragment", "", "isTableOptimization", "<init>", "(Lre/wi;Z)V", "", "cells", "Lmd0/e02;", "theme", "Lvq2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lmd0/e02;)Lvq2/a;", "e", "()Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "d", "()Ljava/util/ArrayList;", "tableData", "Ljd3/k;", "b", PhoneLaunchActivity.TAG, "tableHeaders", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vq2.e */
/* loaded from: classes2.dex */
public final class C78243e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy tableData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy tableHeaders;

    /* compiled from: CompareDataSourceProducer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vq2.e$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<List<? extends Object>, e02, CompareDataSource> {
        public a(Object obj) {
            super(2, obj, C78243e.class, "generateTableSource", "generateTableSource(Ljava/util/List;Lcom/bex/graphqlmodels/type/LodgingCompareRowTheme;)Lcom/eg/shareduicomponents/shoppingcompare/m1/model/CompareDataSource;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final CompareDataSource invoke(List<? extends Object> list, e02 p14) {
            Intrinsics.checkNotNullParameter(p14, "p1");
            return ((C78243e) this.receiver).m245763c(list, p14);
        }
    }

    public C78243e(@NotNull CompareSectionFragment compareSectionFragment, boolean z14) {
        Intrinsics.checkNotNullParameter(compareSectionFragment, "compareSectionFragment");
        this.tableData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: vq2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78243e.m245761g();
            }
        });
        this.tableHeaders = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: vq2.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78243e.m245762h();
            }
        });
        C78244f c78244f = new C78244f();
        c78244f.m245774g(new a(this));
        c78244f.m245775h(m245766f(), compareSectionFragment.m203679a());
        c78244f.m245779l(m245764d(), compareSectionFragment.m203682d());
        if (z14) {
            c78244f.m245778k(m245764d(), compareSectionFragment.m203680b());
        }
        c78244f.m245776i(m245764d(), compareSectionFragment.m203680b());
        if (z14) {
            c78244f.m245777j(m245764d(), compareSectionFragment.m203680b(), compareSectionFragment.m203685g(), compareSectionFragment.m203684f());
        } else {
            c78244f.m245781n(m245764d(), compareSectionFragment.m203685g());
            c78244f.m245780m(m245764d(), compareSectionFragment.m203684f());
        }
    }

    /* renamed from: g */
    public static final ArrayList m245761g() {
        return new ArrayList();
    }

    /* renamed from: h */
    public static final ArrayList m245762h() {
        return new ArrayList();
    }

    /* renamed from: c */
    public CompareDataSource m245763c(List<? extends Object> cells, @NotNull e02 theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        List<? extends Object> list = cells;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<EGDSTableHeader> arrayListM245766f = m245766f();
        if (arrayListM245766f.isEmpty()) {
            List<? extends Object> list2 = cells;
            ArrayList<EGDSTableHeader> arrayList = new ArrayList<>(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                it.next();
                arrayList.add(new EGDSTableHeader("", null, 2, null));
            }
            arrayListM245766f = arrayList;
        }
        return new CompareDataSource(new C36532o(new C36530m(arrayListM245766f, cells)), theme);
    }

    /* renamed from: d */
    public final ArrayList<CompareDataSource> m245764d() {
        return (ArrayList) this.tableData.getValue();
    }

    @NotNull
    /* renamed from: e */
    public List<CompareDataSource> m245765e() {
        return m245764d();
    }

    /* renamed from: f */
    public final ArrayList<EGDSTableHeader> m245766f() {
        return (ArrayList) this.tableHeaders.getValue();
    }
}
