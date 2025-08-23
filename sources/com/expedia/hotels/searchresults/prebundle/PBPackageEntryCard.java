package com.expedia.hotels.searchresults.prebundle;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ee2.C24660q;
import ee2.PBBundledEntryCardAction;
import ee2.PBBundledEntryCardAnalytics;
import ee2.PBBundledEntryCardVO;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PBPackageEntryCard.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R=\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R=\u0010,\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$¨\u0006/"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/prebundle/PBPackageEntryCard;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Content", "(Landroidx/compose/runtime/a;I)V", "", "<set-?>", "sessionID$delegate", "Ln0/i1;", "getSessionID", "()Ljava/lang/String;", "setSessionID", "(Ljava/lang/String;)V", "sessionID", "Lee2/f;", "pbPackageEntryCardData$delegate", "getPbPackageEntryCardData", "()Lee2/f;", "setPbPackageEntryCardData", "(Lee2/f;)V", "pbPackageEntryCardData", "Lkotlin/Function1;", "Lee2/b;", "onExploreClick", "Lkotlin/jvm/functions/Function1;", "getOnExploreClick", "()Lkotlin/jvm/functions/Function1;", "setOnExploreClick", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/ParameterName;", "name", "data", "onDataReceived", "getOnDataReceived", "setOnDataReceived", "Lee2/c;", "onBannerShown", "getOnBannerShown", "setOnBannerShown", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PBPackageEntryCard extends AbstractComposeView {
    public static final int $stable = 8;

    @NotNull
    private Function1<? super PBBundledEntryCardAnalytics, Unit> onBannerShown;

    @NotNull
    private Function1<? super PBBundledEntryCardVO, Unit> onDataReceived;

    @NotNull
    private Function1<? super PBBundledEntryCardAction, Unit> onExploreClick;

    /* renamed from: pbPackageEntryCardData$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 pbPackageEntryCardData;

    /* renamed from: sessionID$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 sessionID;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PBPackageEntryCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$5$lambda$4$lambda$3(PBPackageEntryCard pBPackageEntryCard, PBBundledEntryCardAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        pBPackageEntryCard.onExploreClick.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBannerShown$lambda$2(PBBundledEntryCardAnalytics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDataReceived$lambda$1(PBBundledEntryCardVO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onExploreClick$lambda$0(PBBundledEntryCardAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(1278011516);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1278011516, i14, -1, "com.expedia.hotels.searchresults.prebundle.PBPackageEntryCard.Content (PBPackageEntryCard.kt:33)");
        }
        if (getSessionID().length() > 0) {
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PBPackageSearchEntryCard");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (getPbPackageEntryCardData() == null) {
                interfaceC3048a.mo12271u(136548583);
                kotlin.Function0.m31516e(C76975c.m241308e(1179224806, true, new PBPackageEntryCard$Content$1$1(this), interfaceC3048a, 54), interfaceC3048a, 6);
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a.mo12271u(137195119);
                PBBundledEntryCardVO pbPackageEntryCardData = getPbPackageEntryCardData();
                Intrinsics.m123812g(pbPackageEntryCardData);
                interfaceC3048a.mo12271u(-2073779661);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PBPackageEntryCard.Content$lambda$5$lambda$4$lambda$3(this.f52848d, (PBBundledEntryCardAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
                C24660q.m72918l(pbPackageEntryCardData, null, (Function1) objMo12199O, interfaceC3048a2, 0, 2);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @NotNull
    public final Function1<PBBundledEntryCardAnalytics, Unit> getOnBannerShown() {
        return this.onBannerShown;
    }

    @NotNull
    public final Function1<PBBundledEntryCardVO, Unit> getOnDataReceived() {
        return this.onDataReceived;
    }

    @NotNull
    public final Function1<PBBundledEntryCardAction, Unit> getOnExploreClick() {
        return this.onExploreClick;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PBBundledEntryCardVO getPbPackageEntryCardData() {
        return (PBBundledEntryCardVO) this.pbPackageEntryCardData.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String getSessionID() {
        return (String) this.sessionID.getValue();
    }

    public final void setOnBannerShown(@NotNull Function1<? super PBBundledEntryCardAnalytics, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onBannerShown = function1;
    }

    public final void setOnDataReceived(@NotNull Function1<? super PBBundledEntryCardVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onDataReceived = function1;
    }

    public final void setOnExploreClick(@NotNull Function1<? super PBBundledEntryCardAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onExploreClick = function1;
    }

    public final void setPbPackageEntryCardData(PBBundledEntryCardVO pBBundledEntryCardVO) {
        this.pbPackageEntryCardData.setValue(pBBundledEntryCardVO);
    }

    public final void setSessionID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionID.setValue(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PBPackageEntryCard(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PBPackageEntryCard(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PBPackageEntryCard(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sessionID = C53513x2.m167685f("", null, 2, null);
        this.pbPackageEntryCardData = C53513x2.m167685f(null, null, 2, null);
        this.onExploreClick = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBPackageEntryCard.onExploreClick$lambda$0((PBBundledEntryCardAction) obj);
            }
        };
        this.onDataReceived = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBPackageEntryCard.onDataReceived$lambda$1((PBBundledEntryCardVO) obj);
            }
        };
        this.onBannerShown = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBPackageEntryCard.onBannerShown$lambda$2((PBBundledEntryCardAnalytics) obj);
            }
        };
    }
}
