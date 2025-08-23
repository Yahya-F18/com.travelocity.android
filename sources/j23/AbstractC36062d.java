package j23;

import a33.InterfaceC0215e;
import a43.InterfaceViewOnClickListenerC0240c;
import b33.EGErrorSummaryViewModel;
import b43.InterfaceC6014c;
import b53.InterfaceC6047d;
import b53.InterfaceC6051h;
import b53.InterfaceC6057n;
import b53.InterfaceViewOnClickListenerC6054k;
import c33.InterfaceC7480d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d33.InterfaceC21236d;
import d43.InterfaceC21262c;
import d53.InterfaceC21277d;
import e43.InterfaceC23954f;
import f43.EGProfileMessagingCardAttributes;
import g33.InterfaceViewOnClickListenerC28856d;
import g43.InterfaceC28879e;
import h33.InterfaceViewOnClickListenerC31316c;
import h43.EGDSRadioGroupComposeViewModel;
import i33.EGDSBulletedListViewModel;
import i33.EGDSPlainTextViewModel;
import i33.InterfaceC33605q0;
import i33.InterfaceC33609s0;
import i33.InterfaceC33619x0;
import i33.InterfaceViewOnClickListenerC33595l0;
import i33.SelectViewModel;
import i33.TextInputComposeAttributes;
import i43.InterfaceC33653e;
import io.ably.lib.transport.Defaults;
import j33.InterfaceViewOnClickListenerC36110c;
import k33.InterfaceC38667e;
import k43.InterfaceC38691c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l23.InterfaceViewOnClickListenerC42817f;
import l43.InterfaceViewOnClickListenerC42988c;
import m23.InterfaceC46012d;
import m33.InterfaceC46154c;
import m43.InterfaceC46178c;
import n23.InterfaceC53632e;
import o23.InterfaceC56870c;
import o33.InterfaceViewOnClickListenerC56959f;
import org.jetbrains.annotations.NotNull;
import p23.InterfaceViewOnClickListenerC59376c;
import p33.InterfaceC59461i;
import q23.InterfaceViewOnClickListenerC61881c;
import q33.InterfaceViewOnClickListenerC61919c;
import r23.InterfaceC63601c;
import r33.InterfaceViewOnClickListenerC63619c;
import s33.InterfaceC67891d;
import s43.InterfaceC67911a;
import sb3.EGDSCheckBoxGroupViewModel;
import sb3.EGDSRadioGroupViewModel;
import t23.EGHorizontalContainerViewModel;
import t43.InterfaceC71648c;
import u23.InterfaceC74728d;
import u33.InterfaceC74755f;
import v23.InterfaceViewOnClickListenerC77210c;
import v33.InterfaceViewOnClickListenerC77245c;
import w23.InterfaceC78782d;
import w33.InterfaceC78832g;
import x33.InterfaceC81549c;
import y33.InterfaceC84768f;
import y33.InterfaceC84771i;
import y33.InterfaceViewOnClickListenerC84765c;
import z23.InterfaceC86697e;
import z33.InterfaceViewOnClickListenerC86768c;
import z43.InterfaceC86841c;

/* compiled from: EGCItem.kt */
@Metadata(m122959d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:D\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f \n!\"#$%&'(\b)*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\b\u0010\u000e\u0082\u0001ZRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001¨\u0006\u0096\u0001"}, m122960d2 = {"Lj23/d;", "VM", "", "Lj23/g;", "viewType", "viewModel", "<init>", "(Lj23/g;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "", "I", "()I", "id", "e0", "x0", "c1", "l1", "p1", "z", "o1", "n1", "r0", "b1", "z0", "w0", "s0", "m1", "m0", "c0", "j0", "f0", "h0", "k0", "a1", "v0", "l0", "b0", "g0", "q0", "t0", "i0", "a0", Defaults.ABLY_VERSION_PARAM, "d0", "s", "t", PhoneLaunchActivity.TAG, "o0", "n0", "u", "u0", "k1", "i", "j", "y0", "h", "p0", "o", "d", "g", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "r", "q", "m", "e", "p", "x", "w", "n", "y", "h1", "i1", "j1", "g1", "e1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "f1", "Lj23/d$a;", "Lj23/d$b;", "Lj23/d$c;", "Lj23/d$d;", "Lj23/d$e;", "Lj23/d$f;", "Lj23/d$g;", "Lj23/d$h;", "Lj23/d$i;", "Lj23/d$j;", "Lj23/d$k;", "Lj23/d$l;", "Lj23/d$m;", "Lj23/d$n;", "Lj23/d$o;", "Lj23/d$p;", "Lj23/d$q;", "Lj23/d$r;", "Lj23/d$s;", "Lj23/d$t;", "Lj23/d$u;", "Lj23/d$v;", "Lj23/d$w;", "Lj23/d$x;", "Lj23/d$y;", "Lj23/d$z;", "Lj23/d$a0;", "Lj23/d$b0;", "Lj23/d$c0;", "Lj23/d$d0;", "Lj23/d$e0;", "Lj23/d$f0;", "Lj23/d$g0;", "Lj23/d$h0;", "Lj23/d$i0;", "Lj23/d$j0;", "Lj23/d$k0;", "Lj23/d$l0;", "Lj23/d$m0;", "Lj23/d$n0;", "Lj23/d$o0;", "Lj23/d$p0;", "Lj23/d$q0;", "Lj23/d$r0;", "Lj23/d$s0;", "Lj23/d$t0;", "Lj23/d$u0;", "Lj23/d$v0;", "Lj23/d$w0;", "Lj23/d$x0;", "Lj23/d$y0;", "Lj23/d$z0;", "Lj23/d$a1;", "Lj23/d$b1;", "Lj23/d$c1;", "Lj23/d$d1;", "Lj23/d$e1;", "Lj23/d$f1;", "Lj23/d$g1;", "Lj23/d$h1;", "Lj23/d$i1;", "Lj23/d$j1;", "Lj23/d$k1;", "Lj23/d$l1;", "Lj23/d$m1;", "Lj23/d$n1;", "Lj23/d$o1;", "Lj23/d$p1;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j23.d */
/* loaded from: classes3.dex */
public abstract class AbstractC36062d<VM> {

    /* renamed from: a, reason: from kotlin metadata */
    public final VM viewModel;

    /* renamed from: b, reason: from kotlin metadata */
    public final int id;

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$a;", "Lj23/d;", "Lp23/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp23/c;", "()Lp23/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$a, reason: from toString */
    public static final /* data */ class BottomSheetMenuItem extends AbstractC36062d<InterfaceViewOnClickListenerC59376c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC59376c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC59376c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BottomSheetMenuItem) && Intrinsics.m123810e(this.viewModel, ((BottomSheetMenuItem) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "BottomSheetMenuItem(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$a0;", "Lj23/d;", "Lg33/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lg33/d;", "()Lg33/d;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$a0, reason: from toString */
    public static final /* data */ class FlightBargainFareCard extends AbstractC36062d<InterfaceViewOnClickListenerC28856d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC28856d viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC28856d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightBargainFareCard) && Intrinsics.m123810e(this.viewModel, ((FlightBargainFareCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightBargainFareCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$a1;", "Lj23/d;", "Lm43/c;", "viewModel", "<init>", "(Lm43/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm43/c;", "()Lm43/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$a1, reason: from toString */
    public static final /* data */ class Spacing extends AbstractC36062d<InterfaceC46178c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC46178c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Spacing(@NotNull InterfaceC46178c viewModel) {
            super(EnumC36065g.f138325r, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC46178c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacing) && Intrinsics.m123810e(this.viewModel, ((Spacing) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Spacing(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$b;", "Lj23/d;", "Lr23/c;", "viewModel", "<init>", "(Lr23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lr23/c;", "()Lr23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$b, reason: from toString */
    public static final /* data */ class Carousel extends AbstractC36062d<InterfaceC63601c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC63601c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Carousel(@NotNull InterfaceC63601c viewModel) {
            super(EnumC36065g.f138320m, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC63601c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Carousel) && Intrinsics.m123810e(this.viewModel, ((Carousel) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$b0;", "Lj23/d;", "Lh33/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh33/c;", "()Lh33/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$b0, reason: from toString */
    public static final /* data */ class FlightCard extends AbstractC36062d<InterfaceViewOnClickListenerC31316c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC31316c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC31316c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightCard) && Intrinsics.m123810e(this.viewModel, ((FlightCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$b1;", "Lj23/d;", "Lt43/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt43/c;", "()Lt43/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$b1, reason: from toString */
    public static final /* data */ class Switch extends AbstractC36062d<InterfaceC71648c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC71648c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC71648c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Switch) && Intrinsics.m123810e(this.viewModel, ((Switch) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Switch(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$c;", "Lj23/d;", "Ll23/f;", "viewModel", "<init>", "(Ll23/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll23/f;", "()Ll23/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$c, reason: from toString */
    public static final /* data */ class EGAvatarGroup extends AbstractC36062d<InterfaceViewOnClickListenerC42817f> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC42817f viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGAvatarGroup(@NotNull InterfaceViewOnClickListenerC42817f viewModel) {
            super(EnumC36065g.f138337y0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC42817f mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGAvatarGroup) && Intrinsics.m123810e(this.viewModel, ((EGAvatarGroup) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGAvatarGroup(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$c0;", "Lj23/d;", "Lw33/g;", "viewModel", "<init>", "(Lw33/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw33/g;", "()Lw33/g;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$c0, reason: from toString */
    public static final /* data */ class FlightPathMapCard extends AbstractC36062d<InterfaceC78832g> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC78832g viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightPathMapCard(@NotNull InterfaceC78832g viewModel) {
            super(EnumC36065g.f138326s, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC78832g mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightPathMapCard) && Intrinsics.m123810e(this.viewModel, ((FlightPathMapCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightPathMapCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$c1;", "Lj23/d;", "Lq23/c;", "viewModel", "<init>", "(Lq23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq23/c;", "()Lq23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$c1, reason: from toString */
    public static final /* data */ class TertiaryButton extends AbstractC36062d<InterfaceViewOnClickListenerC61881c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC61881c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TertiaryButton(@NotNull InterfaceViewOnClickListenerC61881c viewModel) {
            super(EnumC36065g.f138321n, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC61881c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TertiaryButton) && Intrinsics.m123810e(this.viewModel, ((TertiaryButton) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiaryButton(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$d;", "Lj23/d;", "Ln23/e;", "viewModel", "<init>", "(Ln23/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln23/e;", "()Ln23/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$d, reason: from toString */
    public static final /* data */ class EGBadge extends AbstractC36062d<InterfaceC53632e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC53632e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGBadge(@NotNull InterfaceC53632e viewModel) {
            super(EnumC36065g.f138310Z, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC53632e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGBadge) && Intrinsics.m123810e(this.viewModel, ((EGBadge) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGBadge(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$d0;", "Lj23/d;", "Li33/l0;", "viewModel", "<init>", "(Li33/l0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/l0;", "()Li33/l0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$d0, reason: from toString */
    public static final /* data */ class FormField extends AbstractC36062d<InterfaceViewOnClickListenerC33595l0> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC33595l0 viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormField(@NotNull InterfaceViewOnClickListenerC33595l0 viewModel) {
            super(EnumC36065g.f138277H, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC33595l0 mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FormField) && Intrinsics.m123810e(this.viewModel, ((FormField) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormField(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$d1;", "Lj23/d;", "Lm23/d;", "viewModel", "<init>", "(Lm23/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm23/d;", "()Lm23/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$d1, reason: from toString */
    public static final /* data */ class TripsBabyQuipRecommendation extends AbstractC36062d<InterfaceC46012d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC46012d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsBabyQuipRecommendation(@NotNull InterfaceC46012d viewModel) {
            super(EnumC36065g.f138300S0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC46012d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsBabyQuipRecommendation) && Intrinsics.m123810e(this.viewModel, ((TripsBabyQuipRecommendation) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsBabyQuipRecommendation(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$e;", "Lj23/d;", "Li33/c;", "viewModel", "<init>", "(Li33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/c;", "()Li33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$e, reason: from toString */
    public static final /* data */ class EGBulletedList extends AbstractC36062d<EGDSBulletedListViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBulletedListViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGBulletedList(@NotNull EGDSBulletedListViewModel viewModel) {
            super(EnumC36065g.f138276G0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGDSBulletedListViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGBulletedList) && Intrinsics.m123810e(this.viewModel, ((EGBulletedList) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGBulletedList(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$e0;", "Lj23/d;", "Lj33/c;", "viewModel", "<init>", "(Lj33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj33/c;", "()Lj33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$e0, reason: from toString */
    public static final /* data */ class FullBleedImage extends AbstractC36062d<InterfaceViewOnClickListenerC36110c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC36110c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FullBleedImage(@NotNull InterfaceViewOnClickListenerC36110c viewModel) {
            super(EnumC36065g.f138311d, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC36110c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FullBleedImage) && Intrinsics.m123810e(this.viewModel, ((FullBleedImage) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "FullBleedImage(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$e1;", "Lj23/d;", "La33/e;", "viewModel", "<init>", "(La33/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La33/e;", "()La33/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$e1, reason: from toString */
    public static final /* data */ class TripsEducationCard extends AbstractC36062d<InterfaceC0215e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC0215e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsEducationCard(@NotNull InterfaceC0215e viewModel) {
            super(EnumC36065g.f138298R0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC0215e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsEducationCard) && Intrinsics.m123810e(this.viewModel, ((TripsEducationCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsEducationCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$f;", "Lj23/d;", "Lsb3/f;", "viewModel", "<init>", "(Lsb3/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsb3/f;", "()Lsb3/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$f, reason: from toString */
    public static final /* data */ class EGCheckBoxGroup extends AbstractC36062d<EGDSCheckBoxGroupViewModel> {

        /* renamed from: d */
        public static final int f138208d = EGDSCheckBoxGroupViewModel.f272745c;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSCheckBoxGroupViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGCheckBoxGroup(@NotNull EGDSCheckBoxGroupViewModel viewModel) {
            super(EnumC36065g.f138272E0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGDSCheckBoxGroupViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGCheckBoxGroup) && Intrinsics.m123810e(this.viewModel, ((EGCheckBoxGroup) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGCheckBoxGroup(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$f0;", "Lj23/d;", "Lk33/e;", "viewModel", "<init>", "(Lk33/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk33/e;", "()Lk33/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$f0, reason: from toString */
    public static final /* data */ class GalleryCarousel extends AbstractC36062d<InterfaceC38667e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC38667e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GalleryCarousel(@NotNull InterfaceC38667e viewModel) {
            super(EnumC36065g.f138335x0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC38667e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GalleryCarousel) && Intrinsics.m123810e(this.viewModel, ((GalleryCarousel) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryCarousel(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$f1;", "Lj23/d;", "Lw23/d;", "viewModel", "<init>", "(Lw23/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw23/d;", "()Lw23/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$f1, reason: from toString */
    public static final /* data */ class TripsItemCustomerSupport extends AbstractC36062d<InterfaceC78782d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC78782d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsItemCustomerSupport(@NotNull InterfaceC78782d viewModel) {
            super(EnumC36065g.f138302T0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC78782d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsItemCustomerSupport) && Intrinsics.m123810e(this.viewModel, ((TripsItemCustomerSupport) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsItemCustomerSupport(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$g;", "Lj23/d;", "Lo23/c;", "viewModel", "<init>", "(Lo23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo23/c;", "()Lo23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$g, reason: from toString */
    public static final /* data */ class EGDSBadge extends AbstractC36062d<InterfaceC56870c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC56870c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGDSBadge(@NotNull InterfaceC56870c viewModel) {
            super(EnumC36065g.f138329u0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC56870c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSBadge) && Intrinsics.m123810e(this.viewModel, ((EGDSBadge) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSBadge(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$g0;", "Lj23/d;", "Lt23/a;", "viewModel", "<init>", "(Lt23/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt23/a;", "()Lt23/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$g0, reason: from toString */
    public static final /* data */ class HorizontalContainer extends AbstractC36062d<EGHorizontalContainerViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGHorizontalContainerViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalContainer(@NotNull EGHorizontalContainerViewModel viewModel) {
            super(EnumC36065g.f138305V, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGHorizontalContainerViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HorizontalContainer) && Intrinsics.m123810e(this.viewModel, ((HorizontalContainer) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalContainer(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$g1;", "Lj23/d;", "Li43/e;", "viewModel", "<init>", "(Li43/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li43/e;", "()Li43/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$g1, reason: from toString */
    public static final /* data */ class TripsReviewCarousel extends AbstractC36062d<InterfaceC33653e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC33653e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsReviewCarousel(@NotNull InterfaceC33653e viewModel) {
            super(EnumC36065g.f138294P0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC33653e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsReviewCarousel) && Intrinsics.m123810e(this.viewModel, ((TripsReviewCarousel) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsReviewCarousel(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$h;", "Lj23/d;", "Li33/q0;", "viewModel", "<init>", "(Li33/q0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/q0;", "()Li33/q0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$h, reason: from toString */
    public static final /* data */ class EGDSTextArea extends AbstractC36062d<InterfaceC33605q0> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC33605q0 viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGDSTextArea(@NotNull InterfaceC33605q0 viewModel) {
            super(EnumC36065g.f138339z0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC33605q0 mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSTextArea) && Intrinsics.m123810e(this.viewModel, ((EGDSTextArea) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSTextArea(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$h0;", "Lj23/d;", "Lm33/c;", "viewModel", "<init>", "(Lm33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lm33/c;", "()Lm33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$h0, reason: from toString */
    public static final /* data */ class IllustrationCard extends AbstractC36062d<InterfaceC46154c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC46154c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IllustrationCard(@NotNull InterfaceC46154c viewModel) {
            super(EnumC36065g.f138323p, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC46154c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IllustrationCard) && Intrinsics.m123810e(this.viewModel, ((IllustrationCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "IllustrationCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$h1;", "Lj23/d;", "Lz43/c;", "viewModel", "<init>", "(Lz43/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lz43/c;", "()Lz43/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$h1, reason: from toString */
    public static final /* data */ class TripsText extends AbstractC36062d<InterfaceC86841c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC86841c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsText(@NotNull InterfaceC86841c viewModel) {
            super(EnumC36065g.f138286L0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC86841c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsText) && Intrinsics.m123810e(this.viewModel, ((TripsText) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsText(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$i;", "Lj23/d;", "Li33/s0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/s0;", "()Li33/s0;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$i, reason: from toString */
    public static final /* data */ class EGDSTextInput extends AbstractC36062d<InterfaceC33609s0> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC33609s0 viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC33609s0 mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSTextInput) && Intrinsics.m123810e(this.viewModel, ((EGDSTextInput) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSTextInput(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$i0;", "Lj23/d;", "Lr33/c;", "viewModel", "<init>", "(Lr33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lr33/c;", "()Lr33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$i0, reason: from toString */
    public static final /* data */ class Image extends AbstractC36062d<InterfaceViewOnClickListenerC63619c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC63619c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(@NotNull InterfaceViewOnClickListenerC63619c viewModel) {
            super(EnumC36065g.f138265B, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC63619c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.viewModel, ((Image) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$i1;", "Lj23/d;", "Li33/s0;", "viewModel", "<init>", "(Li33/s0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/s0;", "()Li33/s0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$i1, reason: from toString */
    public static final /* data */ class TripsTextInputCompat extends AbstractC36062d<InterfaceC33609s0> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC33609s0 viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsTextInputCompat(@NotNull InterfaceC33609s0 viewModel) {
            super(EnumC36065g.f138288M0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC33609s0 mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsTextInputCompat) && Intrinsics.m123810e(this.viewModel, ((TripsTextInputCompat) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsTextInputCompat(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$j;", "Lj23/d;", "Li33/r0;", "viewModel", "<init>", "(Li33/r0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/r0;", "()Li33/r0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$j, reason: from toString */
    public static final /* data */ class EGDSTextInputCompose extends AbstractC36062d<TextInputComposeAttributes> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextInputComposeAttributes viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGDSTextInputCompose(@NotNull TextInputComposeAttributes viewModel) {
            super(EnumC36065g.f138301T, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public TextInputComposeAttributes mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGDSTextInputCompose) && Intrinsics.m123810e(this.viewModel, ((EGDSTextInputCompose) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGDSTextInputCompose(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$j0;", "Lj23/d;", "Lq33/c;", "viewModel", "<init>", "(Lq33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq33/c;", "()Lq33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$j0, reason: from toString */
    public static final /* data */ class ImageTopCard extends AbstractC36062d<InterfaceViewOnClickListenerC61919c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC61919c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageTopCard(@NotNull InterfaceViewOnClickListenerC61919c viewModel) {
            super(EnumC36065g.f138319l, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC61919c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageTopCard) && Intrinsics.m123810e(this.viewModel, ((ImageTopCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageTopCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$j1;", "Lj23/d;", "Lp33/i;", "viewModel", "<init>", "(Lp33/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp33/i;", "()Lp33/i;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$j1, reason: from toString */
    public static final /* data */ class TripsWishList extends AbstractC36062d<InterfaceC59461i> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC59461i viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsWishList(@NotNull InterfaceC59461i viewModel) {
            super(EnumC36065g.f138292O0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC59461i mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsWishList) && Intrinsics.m123810e(this.viewModel, ((TripsWishList) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsWishList(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$k;", "Lj23/d;", "Ld33/d;", "viewModel", "<init>", "(Ld33/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld33/d;", "()Ld33/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$k, reason: from toString */
    public static final /* data */ class EGFlexContainer extends AbstractC36062d<InterfaceC21236d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC21236d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGFlexContainer(@NotNull InterfaceC21236d viewModel) {
            super(EnumC36065g.f138264A0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC21236d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGFlexContainer) && Intrinsics.m123810e(this.viewModel, ((EGFlexContainer) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGFlexContainer(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$k0;", "Lj23/d;", "Lv23/c;", "viewModel", "<init>", "(Lv23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv23/c;", "()Lv23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$k0, reason: from toString */
    public static final /* data */ class InlineNotificationBanner extends AbstractC36062d<InterfaceViewOnClickListenerC77210c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC77210c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InlineNotificationBanner(@NotNull InterfaceViewOnClickListenerC77210c viewModel) {
            super(EnumC36065g.f138324q, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC77210c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InlineNotificationBanner) && Intrinsics.m123810e(this.viewModel, ((InlineNotificationBanner) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineNotificationBanner(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$k1;", "Lj23/d;", "Li33/x0;", "viewModel", "<init>", "(Li33/x0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/x0;", "()Li33/x0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$k1, reason: from toString */
    public static final /* data */ class Typeahead extends AbstractC36062d<InterfaceC33619x0> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC33619x0 viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Typeahead(@NotNull InterfaceC33619x0 viewModel) {
            super(EnumC36065g.f138333w0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC33619x0 mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Typeahead) && Intrinsics.m123810e(this.viewModel, ((Typeahead) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Typeahead(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj23/d$l;", "Lj23/d;", "Lo33/f;", "viewModel", "<init>", "(Lo33/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo33/f;)Lj23/d$l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lo33/f;", "d", "()Lo33/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$l, reason: from toString */
    public static final /* data */ class EGImageSlimCard extends AbstractC36062d<InterfaceViewOnClickListenerC56959f> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC56959f viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGImageSlimCard(@NotNull InterfaceViewOnClickListenerC56959f viewModel) {
            super(EnumC36065g.f138331v0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @NotNull
        /* renamed from: c */
        public final EGImageSlimCard m107899c(@NotNull InterfaceViewOnClickListenerC56959f viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            return new EGImageSlimCard(viewModel);
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC56959f mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGImageSlimCard) && Intrinsics.m123810e(this.viewModel, ((EGImageSlimCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGImageSlimCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$l0;", "Lj23/d;", "Lv33/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv33/c;", "()Lv33/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$l0, reason: from toString */
    public static final /* data */ class LodgingCard extends AbstractC36062d<InterfaceViewOnClickListenerC77245c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC77245c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC77245c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LodgingCard) && Intrinsics.m123810e(this.viewModel, ((LodgingCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj23/d$l1;", "Lj23/d;", "Lb53/n;", "viewModel", "<init>", "(Lb53/n;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb53/n;)Lj23/d$l1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lb53/n;", "d", "()Lb53/n;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$l1, reason: from toString */
    public static final /* data */ class Typography extends AbstractC36062d<InterfaceC6057n> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC6057n viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Typography(@NotNull InterfaceC6057n viewModel) {
            super(EnumC36065g.f138313f, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @NotNull
        /* renamed from: c */
        public final Typography m107902c(@NotNull InterfaceC6057n viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            return new Typography(viewModel);
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC6057n mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Typography) && Intrinsics.m123810e(this.viewModel, ((Typography) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Typography(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$m;", "Lj23/d;", "Ls33/d;", "viewModel", "<init>", "(Ls33/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls33/d;", "()Ls33/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$m, reason: from toString */
    public static final /* data */ class EGLink extends AbstractC36062d<InterfaceC67891d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC67891d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGLink(@NotNull InterfaceC67891d viewModel) {
            super(EnumC36065g.f138270D0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC67891d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGLink) && Intrinsics.m123810e(this.viewModel, ((EGLink) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGLink(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$m0;", "Lj23/d;", "Lw33/g;", "viewModel", "<init>", "(Lw33/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw33/g;", "()Lw33/g;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$m0, reason: from toString */
    public static final /* data */ class MapCard extends AbstractC36062d<InterfaceC78832g> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC78832g viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapCard(@NotNull InterfaceC78832g viewModel) {
            super(EnumC36065g.f138318k, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC78832g mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapCard) && Intrinsics.m123810e(this.viewModel, ((MapCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$m1;", "Lj23/d;", "Lb53/d;", "viewModel", "<init>", "(Lb53/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb53/d;", "()Lb53/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$m1, reason: from toString */
    public static final /* data */ class TypographyColumn extends AbstractC36062d<InterfaceC6047d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC6047d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypographyColumn(@NotNull InterfaceC6047d viewModel) {
            super(EnumC36065g.f138317j, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC6047d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TypographyColumn) && Intrinsics.m123810e(this.viewModel, ((TypographyColumn) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypographyColumn(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$n;", "Lj23/d;", "Lu33/f;", "viewModel", "<init>", "(Lu33/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu33/f;", "()Lu33/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$n, reason: from toString */
    public static final /* data */ class EGLodgingUpgrade extends AbstractC36062d<InterfaceC74755f> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC74755f viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGLodgingUpgrade(@NotNull InterfaceC74755f viewModel) {
            super(EnumC36065g.f138278H0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC74755f mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGLodgingUpgrade) && Intrinsics.m123810e(this.viewModel, ((EGLodgingUpgrade) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGLodgingUpgrade(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$n0;", "Lj23/d;", "", "Ly33/c;", "viewModel", "<init>", "(Ly33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly33/c;", "()Ly33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$n0, reason: from toString */
    public static final /* data */ class MenuListItem extends AbstractC36062d<Object> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC84765c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuListItem(@NotNull InterfaceViewOnClickListenerC84765c viewModel) {
            super(EnumC36065g.f138297R, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC84765c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenuListItem) && Intrinsics.m123810e(this.viewModel, ((MenuListItem) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenuListItem(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$n1;", "Lj23/d;", "Lb53/h;", "viewModel", "<init>", "(Lb53/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb53/h;", "()Lb53/h;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$n1, reason: from toString */
    public static final /* data */ class TypographyInlineLink extends AbstractC36062d<InterfaceC6051h> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC6051h viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypographyInlineLink(@NotNull InterfaceC6051h viewModel) {
            super(EnumC36065g.f138285L, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC6051h mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TypographyInlineLink) && Intrinsics.m123810e(this.viewModel, ((TypographyInlineLink) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypographyInlineLink(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$o;", "Lj23/d;", "Lx33/c;", "viewModel", "<init>", "(Lx33/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx33/c;", "()Lx33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$o, reason: from toString */
    public static final /* data */ class EGMark extends AbstractC36062d<InterfaceC81549c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC81549c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGMark(@NotNull InterfaceC81549c viewModel) {
            super(EnumC36065g.f138309Y, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC81549c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGMark) && Intrinsics.m123810e(this.viewModel, ((EGMark) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGMark(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$o0;", "Lj23/d;", "", "Ly33/f;", "viewModel", "<init>", "(Ly33/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly33/f;", "()Ly33/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$o0, reason: from toString */
    public static final /* data */ class MenuListTitle extends AbstractC36062d<Object> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC84768f viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuListTitle(@NotNull InterfaceC84768f viewModel) {
            super(EnumC36065g.f138295Q, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC84768f mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenuListTitle) && Intrinsics.m123810e(this.viewModel, ((MenuListTitle) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenuListTitle(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$o1;", "Lj23/d;", "Lb53/k;", "viewModel", "<init>", "(Lb53/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb53/k;", "()Lb53/k;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$o1, reason: from toString */
    public static final /* data */ class TypographyLink extends AbstractC36062d<InterfaceViewOnClickListenerC6054k> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC6054k viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypographyLink(@NotNull InterfaceViewOnClickListenerC6054k viewModel) {
            super(EnumC36065g.f138283K, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC6054k mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TypographyLink) && Intrinsics.m123810e(this.viewModel, ((TypographyLink) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypographyLink(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$p;", "Lj23/d;", "Li33/l;", "viewModel", "<init>", "(Li33/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/l;", "()Li33/l;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$p, reason: from toString */
    public static final /* data */ class EGPlainText extends AbstractC36062d<EGDSPlainTextViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSPlainTextViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGPlainText(@NotNull EGDSPlainTextViewModel viewModel) {
            super(EnumC36065g.f138274F0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGDSPlainTextViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGPlainText) && Intrinsics.m123810e(this.viewModel, ((EGPlainText) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGPlainText(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$p0;", "Lj23/d;", "", "Ly33/i;", "viewModel", "<init>", "(Ly33/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly33/i;", "()Ly33/i;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$p0, reason: from toString */
    public static final /* data */ class MenuTitle extends AbstractC36062d<Object> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC84771i viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuTitle(@NotNull InterfaceC84771i viewModel) {
            super(EnumC36065g.f138308X, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC84771i mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenuTitle) && Intrinsics.m123810e(this.viewModel, ((MenuTitle) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenuTitle(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$p1;", "Lj23/d;", "Ld53/d;", "viewModel", "<init>", "(Ld53/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld53/d;", "()Ld53/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$p1, reason: from toString */
    public static final /* data */ class ViewHeading extends AbstractC36062d<InterfaceC21277d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC21277d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHeading(@NotNull InterfaceC21277d viewModel) {
            super(EnumC36065g.f138290N0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC21277d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewHeading) && Intrinsics.m123810e(this.viewModel, ((ViewHeading) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewHeading(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$q;", "Lj23/d;", "Lf43/a;", "viewModel", "<init>", "(Lf43/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf43/a;", "()Lf43/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$q, reason: from toString */
    public static final /* data */ class EGProfileMessagingCard extends AbstractC36062d<EGProfileMessagingCardAttributes> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGProfileMessagingCardAttributes viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGProfileMessagingCard(@NotNull EGProfileMessagingCardAttributes viewModel) {
            super(EnumC36065g.f138268C0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGProfileMessagingCardAttributes mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGProfileMessagingCard) && Intrinsics.m123810e(this.viewModel, ((EGProfileMessagingCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGProfileMessagingCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$q0;", "Lj23/d;", "Lz33/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lz33/c;", "()Lz33/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$q0, reason: from toString */
    public static final /* data */ class MessagingCard extends AbstractC36062d<InterfaceViewOnClickListenerC86768c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC86768c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC86768c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MessagingCard) && Intrinsics.m123810e(this.viewModel, ((MessagingCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessagingCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$r;", "Lj23/d;", "Lg43/e;", "viewModel", "<init>", "(Lg43/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lg43/e;", "()Lg43/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$r, reason: from toString */
    public static final /* data */ class EGProfileSlimCard extends AbstractC36062d<InterfaceC28879e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC28879e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGProfileSlimCard(@NotNull InterfaceC28879e viewModel) {
            super(EnumC36065g.f138266B0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC28879e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGProfileSlimCard) && Intrinsics.m123810e(this.viewModel, ((EGProfileSlimCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGProfileSlimCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$r0;", "Lj23/d;", "La43/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La43/c;", "()La43/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$r0, reason: from toString */
    public static final /* data */ class MoreInfoTrigger extends AbstractC36062d<InterfaceViewOnClickListenerC0240c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC0240c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC0240c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MoreInfoTrigger) && Intrinsics.m123810e(this.viewModel, ((MoreInfoTrigger) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreInfoTrigger(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$s;", "Lj23/d;", "Lsb3/m;", "viewModel", "<init>", "(Lsb3/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsb3/m;", "()Lsb3/m;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$s, reason: from toString */
    public static final /* data */ class EGRadioGroup extends AbstractC36062d<EGDSRadioGroupViewModel> {

        /* renamed from: d */
        public static final int f138246d = EGDSRadioGroupViewModel.f272798b;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSRadioGroupViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGRadioGroup(@NotNull EGDSRadioGroupViewModel viewModel) {
            super(EnumC36065g.f138287M, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGDSRadioGroupViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGRadioGroup) && Intrinsics.m123810e(this.viewModel, ((EGRadioGroup) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGRadioGroup(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$s0;", "Lj23/d;", "Lq23/c;", "viewModel", "<init>", "(Lq23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq23/c;", "()Lq23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$s0, reason: from toString */
    public static final /* data */ class OverlayButton extends AbstractC36062d<InterfaceViewOnClickListenerC61881c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC61881c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OverlayButton(@NotNull InterfaceViewOnClickListenerC61881c viewModel) {
            super(EnumC36065g.f138316i, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC61881c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OverlayButton) && Intrinsics.m123810e(this.viewModel, ((OverlayButton) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverlayButton(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$t;", "Lj23/d;", "Lh43/a;", "viewModel", "<init>", "(Lh43/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh43/a;", "()Lh43/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$t, reason: from toString */
    public static final /* data */ class EGRadioGroupComposeView extends AbstractC36062d<EGDSRadioGroupComposeViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSRadioGroupComposeViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGRadioGroupComposeView(@NotNull EGDSRadioGroupComposeViewModel viewModel) {
            super(EnumC36065g.f138289N, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGDSRadioGroupComposeViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGRadioGroupComposeView) && Intrinsics.m123810e(this.viewModel, ((EGRadioGroupComposeView) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGRadioGroupComposeView(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$t0;", "Lj23/d;", "Lb43/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb43/c;", "()Lb43/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$t0, reason: from toString */
    public static final /* data */ class Pill extends AbstractC36062d<InterfaceC6014c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC6014c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC6014c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pill) && Intrinsics.m123810e(this.viewModel, ((Pill) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pill(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$u;", "Lj23/d;", "Lk43/c;", "viewModel", "<init>", "(Lk43/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk43/c;", "()Lk43/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$u, reason: from toString */
    public static final /* data */ class EGSelect extends AbstractC36062d<InterfaceC38691c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC38691c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGSelect(@NotNull InterfaceC38691c viewModel) {
            super(EnumC36065g.f138291O, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC38691c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGSelect) && Intrinsics.m123810e(this.viewModel, ((EGSelect) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGSelect(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lj23/d$u0;", "Lj23/d;", "Ld43/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld43/c;", "()Ld43/c;", "viewModel", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$u0, reason: from toString */
    public static final /* data */ class PriceAlerts extends AbstractC36062d<InterfaceC21262c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC21262c viewModel;

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC21262c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceAlerts) && Intrinsics.m123810e(this.viewModel, ((PriceAlerts) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceAlerts(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m122960d2 = {"Lj23/d$v;", "Lj23/d;", "Ls43/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$v */
    public static final /* data */ class v extends AbstractC36062d<InterfaceC67911a> {
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$v0;", "Lj23/d;", "Le43/f;", "viewModel", "<init>", "(Le43/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le43/f;", "()Le43/f;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$v0, reason: from toString */
    public static final /* data */ class PriceTable extends AbstractC36062d<InterfaceC23954f> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC23954f viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PriceTable(@NotNull InterfaceC23954f viewModel) {
            super(EnumC36065g.f138327t, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC23954f mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceTable) && Intrinsics.m123810e(this.viewModel, ((PriceTable) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceTable(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$w;", "Lj23/d;", "Lu23/d;", "viewModel", "<init>", "(Lu23/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu23/d;", "()Lu23/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$w, reason: from toString */
    public static final /* data */ class EGTripItemContextualCard extends AbstractC36062d<InterfaceC74728d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC74728d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGTripItemContextualCard(@NotNull InterfaceC74728d viewModel) {
            super(EnumC36065g.f138280I0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC74728d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGTripItemContextualCard) && Intrinsics.m123810e(this.viewModel, ((EGTripItemContextualCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGTripItemContextualCard(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$w0;", "Lj23/d;", "Lq23/c;", "viewModel", "<init>", "(Lq23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq23/c;", "()Lq23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$w0, reason: from toString */
    public static final /* data */ class PrimaryButton extends AbstractC36062d<InterfaceViewOnClickListenerC61881c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC61881c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButton(@NotNull InterfaceViewOnClickListenerC61881c viewModel) {
            super(EnumC36065g.f138315h, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC61881c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButton) && Intrinsics.m123810e(this.viewModel, ((PrimaryButton) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$x;", "Lj23/d;", "Lc33/d;", "viewModel", "<init>", "(Lc33/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc33/d;", "()Lc33/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$x, reason: from toString */
    public static final /* data */ class EGTripItemEventRecommendation extends AbstractC36062d<InterfaceC7480d> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC7480d viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGTripItemEventRecommendation(@NotNull InterfaceC7480d viewModel) {
            super(EnumC36065g.f138296Q0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC7480d mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGTripItemEventRecommendation) && Intrinsics.m123810e(this.viewModel, ((EGTripItemEventRecommendation) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGTripItemEventRecommendation(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$x0;", "Lj23/d;", "Lq23/c;", "viewModel", "<init>", "(Lq23/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq23/c;", "()Lq23/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$x0, reason: from toString */
    public static final /* data */ class SecondaryButton extends AbstractC36062d<InterfaceViewOnClickListenerC61881c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC61881c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondaryButton(@NotNull InterfaceViewOnClickListenerC61881c viewModel) {
            super(EnumC36065g.f138312e, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC61881c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SecondaryButton) && Intrinsics.m123810e(this.viewModel, ((SecondaryButton) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryButton(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$y;", "Lj23/d;", "Lz23/e;", "viewModel", "<init>", "(Lz23/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lz23/e;", "()Lz23/e;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$y, reason: from toString */
    public static final /* data */ class EGTripsDivider extends AbstractC36062d<InterfaceC86697e> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC86697e viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EGTripsDivider(@NotNull InterfaceC86697e viewModel) {
            super(EnumC36065g.f138282J0, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceC86697e mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EGTripsDivider) && Intrinsics.m123810e(this.viewModel, ((EGTripsDivider) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EGTripsDivider(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$y0;", "Lj23/d;", "Li33/p0;", "viewModel", "<init>", "(Li33/p0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li33/p0;", "()Li33/p0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$y0, reason: from toString */
    public static final /* data */ class SelectCompose extends AbstractC36062d<SelectViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectCompose(@NotNull SelectViewModel viewModel) {
            super(EnumC36065g.f138303U, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public SelectViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectCompose) && Intrinsics.m123810e(this.viewModel, ((SelectCompose) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectCompose(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$z;", "Lj23/d;", "Lb33/d;", "viewModel", "<init>", "(Lb33/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lb33/d;", "()Lb33/d;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$z, reason: from toString */
    public static final /* data */ class ErrorSummary extends AbstractC36062d<EGErrorSummaryViewModel> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGErrorSummaryViewModel viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorSummary(@NotNull EGErrorSummaryViewModel viewModel) {
            super(EnumC36065g.f138307W, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public EGErrorSummaryViewModel mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorSummary) && Intrinsics.m123810e(this.viewModel, ((ErrorSummary) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(viewModel=" + this.viewModel + ")";
        }
    }

    /* compiled from: EGCItem.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lj23/d$z0;", "Lj23/d;", "Ll43/c;", "viewModel", "<init>", "(Ll43/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll43/c;", "()Ll43/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j23.d$z0, reason: from toString */
    public static final /* data */ class SlimCard extends AbstractC36062d<InterfaceViewOnClickListenerC42988c> {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceViewOnClickListenerC42988c viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SlimCard(@NotNull InterfaceViewOnClickListenerC42988c viewModel) {
            super(EnumC36065g.f138314g, viewModel, null);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.viewModel = viewModel;
        }

        @Override // j23.AbstractC36062d
        @NotNull
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public InterfaceViewOnClickListenerC42988c mo107865b() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SlimCard) && Intrinsics.m123810e(this.viewModel, ((SlimCard) other).viewModel);
        }

        public int hashCode() {
            return this.viewModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "SlimCard(viewModel=" + this.viewModel + ")";
        }
    }

    public /* synthetic */ AbstractC36062d(EnumC36065g enumC36065g, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC36065g, obj);
    }

    /* renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: b */
    public VM mo107865b() {
        return this.viewModel;
    }

    public AbstractC36062d(EnumC36065g enumC36065g, VM vm4) {
        this.viewModel = vm4;
        this.id = enumC36065g.ordinal();
    }
}
