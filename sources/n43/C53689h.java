package n43;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o43.C56983b;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: StepIndicatorWidgetVM.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\"\u0010#\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00050\u00050 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\"\u0010'\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u0011\"\u0004\b\u001e\u0010&R%\u0010*\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00050\u00050 8\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b\u0017\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Ln43/h;", "", "", "Lp43/d;", "stepIndicatorItemDataList", "", "firstItemStartPadding", "lastItemEndPadding", "Ln43/c;", "stepIndicatorListener", "badgeIconId", "<init>", "(Ljava/util/List;IILn43/c;Ljava/lang/Integer;)V", "", "e", "()V", "g", "()I", "Lo43/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo43/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "I", "d", "Ln43/c;", "()Ln43/c;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "stepIndicatorListSize", "Lvt3/b;", "kotlin.jvm.PlatformType", "Lvt3/b;", "stepIndicatorItemClickedSubject", "h", "getItemMargin", "(I)V", "itemMargin", "i", "()Lvt3/b;", "scrollToCurrentItemSubject", "Lxs3/c;", "j", "Lxs3/c;", "disposable", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n43.h */
/* loaded from: classes3.dex */
public final class C53689h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceViewOnClickListenerC59475d> stepIndicatorItemDataList;

    /* renamed from: b, reason: from kotlin metadata */
    public final int firstItemStartPadding;

    /* renamed from: c, reason: from kotlin metadata */
    public final int lastItemEndPadding;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC53684c stepIndicatorListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final Integer badgeIconId;

    /* renamed from: f, reason: from kotlin metadata */
    public int stepIndicatorListSize;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Integer> stepIndicatorItemClickedSubject;

    /* renamed from: h, reason: from kotlin metadata */
    public int itemMargin;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C78332b<Integer> scrollToCurrentItemSubject;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC83962c disposable;

    /* compiled from: StepIndicatorWidgetVM.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n43.h$a */
    public static final class a<T> implements InterfaceC88517g {
        public a() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer num) {
            InterfaceC53684c stepIndicatorListener = C53689h.this.getStepIndicatorListener();
            if (stepIndicatorListener != null) {
                Intrinsics.m123812g(num);
                stepIndicatorListener.onStepIndicatorItemClick(num.intValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C53689h(@NotNull List<? extends InterfaceViewOnClickListenerC59475d> stepIndicatorItemDataList, int i14, int i15, InterfaceC53684c interfaceC53684c, Integer num) {
        Intrinsics.checkNotNullParameter(stepIndicatorItemDataList, "stepIndicatorItemDataList");
        this.stepIndicatorItemDataList = stepIndicatorItemDataList;
        this.firstItemStartPadding = i14;
        this.lastItemEndPadding = i15;
        this.stepIndicatorListener = interfaceC53684c;
        this.badgeIconId = num;
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.stepIndicatorItemClickedSubject = c78332bM246056c;
        C78332b<Integer> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.scrollToCurrentItemSubject = c78332bM246056c2;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new a());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        this.disposable = interfaceC83962cSubscribe;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getBadgeIconId() {
        return this.badgeIconId;
    }

    @NotNull
    /* renamed from: b */
    public final C78332b<Integer> m168358b() {
        return this.scrollToCurrentItemSubject;
    }

    @NotNull
    /* renamed from: c */
    public final C56983b m168359c() {
        return new C56983b(this.stepIndicatorItemDataList, new Pair(Integer.valueOf(this.firstItemStartPadding), Integer.valueOf(this.lastItemEndPadding)), this.stepIndicatorItemClickedSubject, this.itemMargin);
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC53684c getStepIndicatorListener() {
        return this.stepIndicatorListener;
    }

    /* renamed from: e */
    public final void m168361e() {
        this.stepIndicatorListSize = this.stepIndicatorItemDataList.size();
        Iterator<InterfaceViewOnClickListenerC59475d> it = this.stepIndicatorItemDataList.iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            } else if (it.next().isSelected()) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 != -1) {
            this.scrollToCurrentItemSubject.onNext(Integer.valueOf(i14));
        }
    }

    /* renamed from: f */
    public final void m168362f(int i14) {
        this.itemMargin = i14;
    }

    /* renamed from: g, reason: from getter */
    public final int getStepIndicatorListSize() {
        return this.stepIndicatorListSize;
    }

    public /* synthetic */ C53689h(List list, int i14, int i15, InterfaceC53684c interfaceC53684c, Integer num, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i14, i15, (i16 & 8) != 0 ? null : interfaceC53684c, (i16 & 16) != 0 ? null : num);
    }
}
