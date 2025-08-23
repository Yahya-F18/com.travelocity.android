package o43;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p43.AbstractC59473b;
import p43.EnumC59476e;
import p43.InterfaceViewOnClickListenerC59475d;
import s43.C67912b;
import s43.C67913c;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: StepIndicatorWidgetAdapterVM.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00150\u00150\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0019\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0018¨\u0006("}, m122960d2 = {"Lo43/b;", "", "", "Lp43/d;", "stepIndicatorList", "Lkotlin/Pair;", "", "firstLastItemPadding", "Lvt3/b;", "stepIndicatorItemClickedSubject", "itemMargin", "<init>", "(Ljava/util/List;Lkotlin/Pair;Lvt3/b;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "position", "d", "(I)I", "Ls43/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Ls43/c;", "", "e", "()V", "Ljava/util/List;", "b", "Lkotlin/Pair;", "Lvt3/b;", "I", "kotlin.jvm.PlatformType", "()Lvt3/b;", "listChangeNotificationSubject", "Lxs3/b;", PhoneLaunchActivity.TAG, "Lxs3/b;", "compositeDisposable", "", "Lp43/b;", "g", "stepIndicatorAdapterDataList", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o43.b */
/* loaded from: classes3.dex */
public final class C56983b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceViewOnClickListenerC59475d> stepIndicatorList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> firstLastItemPadding;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Integer> stepIndicatorItemClickedSubject;

    /* renamed from: d, reason: from kotlin metadata */
    public final int itemMargin;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Unit> listChangeNotificationSubject;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C83961b compositeDisposable;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC59473b> stepIndicatorAdapterDataList;

    /* JADX WARN: Multi-variable type inference failed */
    public C56983b(@NotNull List<? extends InterfaceViewOnClickListenerC59475d> stepIndicatorList, @NotNull Pair<Integer, Integer> firstLastItemPadding, @NotNull C78332b<Integer> stepIndicatorItemClickedSubject, int i14) {
        Intrinsics.checkNotNullParameter(stepIndicatorList, "stepIndicatorList");
        Intrinsics.checkNotNullParameter(firstLastItemPadding, "firstLastItemPadding");
        Intrinsics.checkNotNullParameter(stepIndicatorItemClickedSubject, "stepIndicatorItemClickedSubject");
        this.stepIndicatorList = stepIndicatorList;
        this.firstLastItemPadding = firstLastItemPadding;
        this.stepIndicatorItemClickedSubject = stepIndicatorItemClickedSubject;
        this.itemMargin = i14;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.listChangeNotificationSubject = c78332bM246056c;
        this.compositeDisposable = new C83961b();
        this.stepIndicatorAdapterDataList = new ArrayList();
        Iterator it = stepIndicatorList.iterator();
        while (it.hasNext()) {
            this.stepIndicatorAdapterDataList.add(new AbstractC59473b.a((InterfaceViewOnClickListenerC59475d) it.next(), EnumC59476e.f236299d));
        }
    }

    /* renamed from: a */
    public final int m177648a() {
        return this.stepIndicatorAdapterDataList.size();
    }

    @NotNull
    /* renamed from: b */
    public final C78332b<Unit> m177649b() {
        return this.listChangeNotificationSubject;
    }

    @NotNull
    /* renamed from: c */
    public final C67913c m177650c(int position) {
        C78332b<Integer> c78332b = this.stepIndicatorItemClickedSubject;
        AbstractC59473b abstractC59473b = this.stepIndicatorAdapterDataList.get(position);
        Intrinsics.m123813h(abstractC59473b, "null cannot be cast to non-null type com.egcomponents.stepIndicator.data.StepIndicatorAdapterData.RegularStep");
        return new C67912b(c78332b, (AbstractC59473b.a) abstractC59473b, m177648a(), this.firstLastItemPadding.m122970e().intValue(), this.firstLastItemPadding.m122971f().intValue(), this.itemMargin);
    }

    /* renamed from: d */
    public final int m177651d(int position) {
        return this.stepIndicatorAdapterDataList.get(position).getViewType().ordinal();
    }

    /* renamed from: e */
    public final void m177652e() {
        this.compositeDisposable.dispose();
    }
}
