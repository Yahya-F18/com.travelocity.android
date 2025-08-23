package e52;

import android.content.Context;
import as.FlightsExperienceActionButtonFragment;
import c32.FlightsToastData;
import c52.FlightDetailsSheetData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iz2.HttpURI;
import java.util.List;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.f81;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsAction;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsSearchCriteriaChangeAction;
import p415lq.FlightsSelectionActionFragment;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsNavigateToDetailsAction;

/* compiled from: FlightsAction.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0014\u0012\u0013\u0014\u0015\u0016\r\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f \u000f!\"#B\u0015\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\u0082\u0001\u0014$%&'()*+,-./01234567¨\u00068"}, m122960d2 = {"Le52/c;", "", "Le52/d;", "analytics", "<init>", "(Le52/d;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le52/d;", "()Le52/d;", "m", "o", "l", "n", PhoneLaunchActivity.TAG, "r", "q", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "p", "t", "s", "k", "j", "i", "e", "d", "Le52/c$a;", "Le52/c$b;", "Le52/c$c;", "Le52/c$d;", "Le52/c$e;", "Le52/c$f;", "Le52/c$g;", "Le52/c$h;", "Le52/c$i;", "Le52/c$j;", "Le52/c$k;", "Le52/c$l;", "Le52/c$m;", "Le52/c$n;", "Le52/c$o;", "Le52/c$p;", "Le52/c$q;", "Le52/c$r;", "Le52/c$s;", "Le52/c$t;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.c */
/* loaded from: classes19.dex */
public abstract class AbstractC24049c {

    /* renamed from: b */
    public static final int f84814b = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final FlightsActionAnalytics analytics;

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u0012¨\u0006!"}, m122960d2 = {"Le52/c$a;", "Le52/c;", "Le52/d;", "analytics", "", "learnMoreDialogId", "<init>", "(Le52/d;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$a, reason: from toString */
    public static final /* data */ class FlightPriceDropProtectionLinkMoreAction extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String learnMoreDialogId;

        public FlightPriceDropProtectionLinkMoreAction(FlightsActionAnalytics c24052d, String str) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.learnMoreDialogId = str;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightPriceDropProtectionLinkMoreAction, Unit> function1M70906p;
            if (onAction == null || (function1M70906p = onAction.m70906p()) == null) {
                return;
            }
            function1M70906p.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final String getLearnMoreDialogId() {
            return this.learnMoreDialogId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightPriceDropProtectionLinkMoreAction)) {
                return false;
            }
            FlightPriceDropProtectionLinkMoreAction flightPriceDropProtectionLinkMoreAction = (FlightPriceDropProtectionLinkMoreAction) other;
            return Intrinsics.m123810e(this.analytics, flightPriceDropProtectionLinkMoreAction.analytics) && Intrinsics.m123810e(this.learnMoreDialogId, flightPriceDropProtectionLinkMoreAction.learnMoreDialogId);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            String str = this.learnMoreDialogId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightPriceDropProtectionLinkMoreAction(analytics=" + this.analytics + ", learnMoreDialogId=" + this.learnMoreDialogId + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$b;", "Le52/c;", "Le52/d;", "analytics", "Lwr/h4;", "flightsBoundNavigation", "<init>", "(Le52/d;Lwr/h4;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lwr/h4;", "()Lwr/h4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$b, reason: from toString */
    public static final /* data */ class FlightsBoundNavigation extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsBoundNavigationAction flightsBoundNavigation;

        public FlightsBoundNavigation(FlightsActionAnalytics c24052d, FlightsBoundNavigationAction flightsBoundNavigationAction) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsBoundNavigation = flightsBoundNavigationAction;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<FlightsBoundNavigation, Context, Unit> function2M70892b;
            if (context == null || onAction == null || (function2M70892b = onAction.m70892b()) == null) {
                return;
            }
            function2M70892b.invoke(this, context);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsBoundNavigationAction getFlightsBoundNavigation() {
            return this.flightsBoundNavigation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsBoundNavigation)) {
                return false;
            }
            FlightsBoundNavigation flightsBoundNavigation = (FlightsBoundNavigation) other;
            return Intrinsics.m123810e(this.analytics, flightsBoundNavigation.analytics) && Intrinsics.m123810e(this.flightsBoundNavigation, flightsBoundNavigation.flightsBoundNavigation);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsBoundNavigationAction flightsBoundNavigationAction = this.flightsBoundNavigation;
            return iHashCode + (flightsBoundNavigationAction != null ? flightsBoundNavigationAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsBoundNavigation(analytics=" + this.analytics + ", flightsBoundNavigation=" + this.flightsBoundNavigation + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$c;", "Le52/c;", "Le52/d;", "analytics", "Llq/f4;", "flightsSelectionAction", "<init>", "(Le52/d;Llq/f4;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/f4;", "()Llq/f4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$c, reason: from toString */
    public static final /* data */ class FlightsClickAction extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsClickActionFragment flightsSelectionAction;

        public FlightsClickAction(FlightsActionAnalytics c24052d, FlightsClickActionFragment flightsClickActionFragment) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsSelectionAction = flightsClickActionFragment;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<FlightsClickAction, Context, Unit> function2M70893c;
            if (context == null || onAction == null || (function2M70893c = onAction.m70893c()) == null) {
                return;
            }
            function2M70893c.invoke(this, context);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsClickActionFragment getFlightsSelectionAction() {
            return this.flightsSelectionAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsClickAction)) {
                return false;
            }
            FlightsClickAction flightsClickAction = (FlightsClickAction) other;
            return Intrinsics.m123810e(this.analytics, flightsClickAction.analytics) && Intrinsics.m123810e(this.flightsSelectionAction, flightsClickAction.flightsSelectionAction);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsClickActionFragment flightsClickActionFragment = this.flightsSelectionAction;
            return iHashCode + (flightsClickActionFragment != null ? flightsClickActionFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsClickAction(analytics=" + this.analytics + ", flightsSelectionAction=" + this.flightsSelectionAction + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(¨\u0006)"}, m122960d2 = {"Le52/c$d;", "Le52/c;", "Le52/d;", "analytics", "", "Lwr/k6;", "dnfData", "Luq/i0$e;", "lastSelectedOfferTokens", "<init>", "(Le52/d;Ljava/util/List;Luq/i0$e;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Luq/i0$e;", "()Luq/i0$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$d, reason: from toString */
    public static final /* data */ class FlightsDetailsAndFareData extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsDetailsAndFaresPresentation> dnfData;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokens;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsDetailsAndFareData(FlightsActionAnalytics c24052d, @NotNull List<FlightsDetailsAndFaresPresentation> dnfData, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation eVar) {
            super(c24052d, null);
            Intrinsics.checkNotNullParameter(dnfData, "dnfData");
            this.analytics = c24052d;
            this.dnfData = dnfData;
            this.lastSelectedOfferTokens = eVar;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsDetailsAndFareData, Unit> function1M70903m;
            if (onAction == null || (function1M70903m = onAction.m70903m()) == null) {
                return;
            }
            function1M70903m.invoke(this);
        }

        @NotNull
        /* renamed from: c */
        public final List<FlightsDetailsAndFaresPresentation> m70843c() {
            return this.dnfData;
        }

        /* renamed from: d, reason: from getter */
        public final FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation getLastSelectedOfferTokens() {
            return this.lastSelectedOfferTokens;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsDetailsAndFareData)) {
                return false;
            }
            FlightsDetailsAndFareData flightsDetailsAndFareData = (FlightsDetailsAndFareData) other;
            return Intrinsics.m123810e(this.analytics, flightsDetailsAndFareData.analytics) && Intrinsics.m123810e(this.dnfData, flightsDetailsAndFareData.dnfData) && Intrinsics.m123810e(this.lastSelectedOfferTokens, flightsDetailsAndFareData.lastSelectedOfferTokens);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (((c24052d == null ? 0 : c24052d.hashCode()) * 31) + this.dnfData.hashCode()) * 31;
            FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation eVar = this.lastSelectedOfferTokens;
            return iHashCode + (eVar != null ? eVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsDetailsAndFareData(analytics=" + this.analytics + ", dnfData=" + this.dnfData + ", lastSelectedOfferTokens=" + this.lastSelectedOfferTokens + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$e;", "Le52/c;", "Le52/d;", "analytics", "Lc52/b;", "flightDetailsSheetData", "<init>", "(Le52/d;Lc52/b;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lc52/b;", "()Lc52/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$e, reason: from toString */
    public static final /* data */ class FlightsDetailsLinkClick extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDetailsSheetData flightDetailsSheetData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsDetailsLinkClick(FlightsActionAnalytics c24052d, @NotNull FlightDetailsSheetData flightDetailsSheetData) {
            super(c24052d, null);
            Intrinsics.checkNotNullParameter(flightDetailsSheetData, "flightDetailsSheetData");
            this.analytics = c24052d;
            this.flightDetailsSheetData = flightDetailsSheetData;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsDetailsLinkClick, Unit> function1M70891a;
            if (onAction == null || (function1M70891a = onAction.m70891a()) == null) {
                return;
            }
            function1M70891a.invoke(this);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightDetailsSheetData getFlightDetailsSheetData() {
            return this.flightDetailsSheetData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsDetailsLinkClick)) {
                return false;
            }
            FlightsDetailsLinkClick flightsDetailsLinkClick = (FlightsDetailsLinkClick) other;
            return Intrinsics.m123810e(this.analytics, flightsDetailsLinkClick.analytics) && Intrinsics.m123810e(this.flightDetailsSheetData, flightsDetailsLinkClick.flightDetailsSheetData);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            return ((c24052d == null ? 0 : c24052d.hashCode()) * 31) + this.flightDetailsSheetData.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsDetailsLinkClick(analytics=" + this.analytics + ", flightDetailsSheetData=" + this.flightDetailsSheetData + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$f;", "Le52/c;", "Le52/d;", "analytics", "Lwr/ua;", "flightsNavigateToDetails", "<init>", "(Le52/d;Lwr/ua;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lwr/ua;", "()Lwr/ua;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$f, reason: from toString */
    public static final /* data */ class FlightsNavigateToDetails extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsNavigateToDetailsAction flightsNavigateToDetails;

        public FlightsNavigateToDetails(FlightsActionAnalytics c24052d, FlightsNavigateToDetailsAction flightsNavigateToDetailsAction) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsNavigateToDetails = flightsNavigateToDetailsAction;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<FlightsNavigateToDetails, Context, Unit> function2M70895e;
            if (context == null || onAction == null || (function2M70895e = onAction.m70895e()) == null) {
                return;
            }
            function2M70895e.invoke(this, context);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsNavigateToDetailsAction getFlightsNavigateToDetails() {
            return this.flightsNavigateToDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsNavigateToDetails)) {
                return false;
            }
            FlightsNavigateToDetails flightsNavigateToDetails = (FlightsNavigateToDetails) other;
            return Intrinsics.m123810e(this.analytics, flightsNavigateToDetails.analytics) && Intrinsics.m123810e(this.flightsNavigateToDetails, flightsNavigateToDetails.flightsNavigateToDetails);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = this.flightsNavigateToDetails;
            return iHashCode + (flightsNavigateToDetailsAction != null ? flightsNavigateToDetailsAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsNavigateToDetails(analytics=" + this.analytics + ", flightsNavigateToDetails=" + this.flightsNavigateToDetails + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b$\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b)\u0010,¨\u0006-"}, m122960d2 = {"Le52/c$g;", "Le52/c;", "Le52/d;", "analytics", "Lwr/k6;", "detailsAndFaresPresentation", "", "legIndex", "fareScrollIndex", "Lmd0/c81;", "selectedTokensInput", "<init>", "(Le52/d;Lwr/k6;IILmd0/c81;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lwr/k6;", "()Lwr/k6;", "e", "I", PhoneLaunchActivity.TAG, "g", "Lmd0/c81;", "()Lmd0/c81;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$g, reason: from toString */
    public static final /* data */ class FlightsNavigateToDetailsAndFares extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsDetailsAndFaresPresentation detailsAndFaresPresentation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int legIndex;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int fareScrollIndex;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final FlightsOneClickFareLastSelectedTokensInput selectedTokensInput;

        public FlightsNavigateToDetailsAndFares(FlightsActionAnalytics c24052d, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.detailsAndFaresPresentation = flightsDetailsAndFaresPresentation;
            this.legIndex = i14;
            this.fareScrollIndex = i15;
            this.selectedTokensInput = flightsOneClickFareLastSelectedTokensInput;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsNavigateToDetailsAndFares, Unit> function1M70896f;
            if (onAction == null || (function1M70896f = onAction.m70896f()) == null) {
                return;
            }
            function1M70896f.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsDetailsAndFaresPresentation getDetailsAndFaresPresentation() {
            return this.detailsAndFaresPresentation;
        }

        /* renamed from: d, reason: from getter */
        public final int getFareScrollIndex() {
            return this.fareScrollIndex;
        }

        /* renamed from: e, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsNavigateToDetailsAndFares)) {
                return false;
            }
            FlightsNavigateToDetailsAndFares flightsNavigateToDetailsAndFares = (FlightsNavigateToDetailsAndFares) other;
            return Intrinsics.m123810e(this.analytics, flightsNavigateToDetailsAndFares.analytics) && Intrinsics.m123810e(this.detailsAndFaresPresentation, flightsNavigateToDetailsAndFares.detailsAndFaresPresentation) && this.legIndex == flightsNavigateToDetailsAndFares.legIndex && this.fareScrollIndex == flightsNavigateToDetailsAndFares.fareScrollIndex && Intrinsics.m123810e(this.selectedTokensInput, flightsNavigateToDetailsAndFares.selectedTokensInput);
        }

        /* renamed from: f, reason: from getter */
        public final FlightsOneClickFareLastSelectedTokensInput getSelectedTokensInput() {
            return this.selectedTokensInput;
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.detailsAndFaresPresentation;
            int iHashCode2 = (((((iHashCode + (flightsDetailsAndFaresPresentation == null ? 0 : flightsDetailsAndFaresPresentation.hashCode())) * 31) + Integer.hashCode(this.legIndex)) * 31) + Integer.hashCode(this.fareScrollIndex)) * 31;
            FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = this.selectedTokensInput;
            return iHashCode2 + (flightsOneClickFareLastSelectedTokensInput != null ? flightsOneClickFareLastSelectedTokensInput.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsNavigateToDetailsAndFares(analytics=" + this.analytics + ", detailsAndFaresPresentation=" + this.detailsAndFaresPresentation + ", legIndex=" + this.legIndex + ", fareScrollIndex=" + this.fareScrollIndex + ", selectedTokensInput=" + this.selectedTokensInput + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010\u0017¨\u0006&"}, m122960d2 = {"Le52/c$h;", "Le52/c;", "Le52/d;", "analytics", "Llq/p1;", "flightsNavigateToSearchResults", "", "legIndex", "<init>", "(Le52/d;Llq/p1;I)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/p1;", "()Llq/p1;", "e", "I", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$h, reason: from toString */
    public static final /* data */ class FlightsNavigateToSearchResults extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsAction flightsNavigateToSearchResults;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int legIndex;

        public FlightsNavigateToSearchResults(FlightsActionAnalytics c24052d, FlightsAction flightsAction, int i14) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsNavigateToSearchResults = flightsAction;
            this.legIndex = i14;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsNavigateToSearchResults, Unit> function1M70899i;
            if (onAction == null || (function1M70899i = onAction.m70899i()) == null) {
                return;
            }
            function1M70899i.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsAction getFlightsNavigateToSearchResults() {
            return this.flightsNavigateToSearchResults;
        }

        /* renamed from: d, reason: from getter */
        public final int getLegIndex() {
            return this.legIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsNavigateToSearchResults)) {
                return false;
            }
            FlightsNavigateToSearchResults flightsNavigateToSearchResults = (FlightsNavigateToSearchResults) other;
            return Intrinsics.m123810e(this.analytics, flightsNavigateToSearchResults.analytics) && Intrinsics.m123810e(this.flightsNavigateToSearchResults, flightsNavigateToSearchResults.flightsNavigateToSearchResults) && this.legIndex == flightsNavigateToSearchResults.legIndex;
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsAction flightsAction = this.flightsNavigateToSearchResults;
            return ((iHashCode + (flightsAction != null ? flightsAction.hashCode() : 0)) * 31) + Integer.hashCode(this.legIndex);
        }

        @NotNull
        public String toString() {
            return "FlightsNavigateToSearchResults(analytics=" + this.analytics + ", flightsNavigateToSearchResults=" + this.flightsNavigateToSearchResults + ", legIndex=" + this.legIndex + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&¨\u0006'"}, m122960d2 = {"Le52/c$i;", "Le52/c;", "Le52/d;", "analytics", "", "checked", "Llq/j;", "clientActionFragment", "<init>", "(Le52/d;ZLlq/j;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Z", "()Z", "e", "Llq/j;", "()Llq/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$i, reason: from toString */
    public static final /* data */ class FlightsPriceDropProtectionToggleChange extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean checked;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientActionFragment clientActionFragment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsPriceDropProtectionToggleChange(FlightsActionAnalytics c24052d, boolean z14, @NotNull ClientActionFragment clientActionFragment) {
            super(c24052d, null);
            Intrinsics.checkNotNullParameter(clientActionFragment, "clientActionFragment");
            this.analytics = c24052d;
            this.checked = z14;
            this.clientActionFragment = clientActionFragment;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsPriceDropProtectionToggleChange, Unit> function1M70900j;
            if (onAction == null || (function1M70900j = onAction.m70900j()) == null) {
                return;
            }
            function1M70900j.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ClientActionFragment getClientActionFragment() {
            return this.clientActionFragment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsPriceDropProtectionToggleChange)) {
                return false;
            }
            FlightsPriceDropProtectionToggleChange flightsPriceDropProtectionToggleChange = (FlightsPriceDropProtectionToggleChange) other;
            return Intrinsics.m123810e(this.analytics, flightsPriceDropProtectionToggleChange.analytics) && this.checked == flightsPriceDropProtectionToggleChange.checked && Intrinsics.m123810e(this.clientActionFragment, flightsPriceDropProtectionToggleChange.clientActionFragment);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            return ((((c24052d == null ? 0 : c24052d.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + this.clientActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsPriceDropProtectionToggleChange(analytics=" + this.analytics + ", checked=" + this.checked + ", clientActionFragment=" + this.clientActionFragment + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u0012¨\u0006!"}, m122960d2 = {"Le52/c$j;", "Le52/c;", "Le52/d;", "analytics", "", "deeplinkUrl", "<init>", "(Le52/d;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$j, reason: from toString */
    public static final /* data */ class FlightsPriceSummaryDialogMessagingCardClick extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String deeplinkUrl;

        public FlightsPriceSummaryDialogMessagingCardClick(FlightsActionAnalytics c24052d, String str) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.deeplinkUrl = str;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsPriceSummaryDialogMessagingCardClick, Unit> function1M70901k;
            if (onAction == null || (function1M70901k = onAction.m70901k()) == null) {
                return;
            }
            function1M70901k.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsPriceSummaryDialogMessagingCardClick)) {
                return false;
            }
            FlightsPriceSummaryDialogMessagingCardClick flightsPriceSummaryDialogMessagingCardClick = (FlightsPriceSummaryDialogMessagingCardClick) other;
            return Intrinsics.m123810e(this.analytics, flightsPriceSummaryDialogMessagingCardClick.analytics) && Intrinsics.m123810e(this.deeplinkUrl, flightsPriceSummaryDialogMessagingCardClick.deeplinkUrl);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            String str = this.deeplinkUrl;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsPriceSummaryDialogMessagingCardClick(analytics=" + this.analytics + ", deeplinkUrl=" + this.deeplinkUrl + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'¨\u0006("}, m122960d2 = {"Le52/c$k;", "Le52/c;", "Le52/d;", "analytics", "Las/x0$b;", "clientAction", "Llq/a5;", "stepperDialog", "<init>", "(Le52/d;Las/x0$b;Llq/a5;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Las/x0$b;", "()Las/x0$b;", "e", "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$k, reason: from toString */
    public static final /* data */ class FlightsPriceSummaryNavigateToNextStep extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsExperienceActionButtonFragment.ClientAction clientAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final FlightsDialogFragment stepperDialog;

        public FlightsPriceSummaryNavigateToNextStep(FlightsActionAnalytics c24052d, FlightsExperienceActionButtonFragment.ClientAction clientAction, FlightsDialogFragment flightsDialogFragment) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.clientAction = clientAction;
            this.stepperDialog = flightsDialogFragment;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsPriceSummaryNavigateToNextStep, Unit> function1M70897g;
            if (onAction == null || (function1M70897g = onAction.m70897g()) == null) {
                return;
            }
            function1M70897g.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsExperienceActionButtonFragment.ClientAction getClientAction() {
            return this.clientAction;
        }

        /* renamed from: d, reason: from getter */
        public final FlightsDialogFragment getStepperDialog() {
            return this.stepperDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsPriceSummaryNavigateToNextStep)) {
                return false;
            }
            FlightsPriceSummaryNavigateToNextStep flightsPriceSummaryNavigateToNextStep = (FlightsPriceSummaryNavigateToNextStep) other;
            return Intrinsics.m123810e(this.analytics, flightsPriceSummaryNavigateToNextStep.analytics) && Intrinsics.m123810e(this.clientAction, flightsPriceSummaryNavigateToNextStep.clientAction) && Intrinsics.m123810e(this.stepperDialog, flightsPriceSummaryNavigateToNextStep.stepperDialog);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsExperienceActionButtonFragment.ClientAction clientAction = this.clientAction;
            int iHashCode2 = (iHashCode + (clientAction == null ? 0 : clientAction.hashCode())) * 31;
            FlightsDialogFragment flightsDialogFragment = this.stepperDialog;
            return iHashCode2 + (flightsDialogFragment != null ? flightsDialogFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsPriceSummaryNavigateToNextStep(analytics=" + this.analytics + ", clientAction=" + this.clientAction + ", stepperDialog=" + this.stepperDialog + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014¨\u0006("}, m122960d2 = {"Le52/c$l;", "Le52/c;", "Le52/d;", "analytics", "Liz2/a;", "uri", "", "relativePath", "<init>", "(Le52/d;Liz2/a;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Liz2/a;", "getUri", "()Liz2/a;", "e", "Ljava/lang/String;", "getRelativePath", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.c$l, reason: from toString */
    public static final /* data */ class FlightsRedirectOrDialog extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final HttpURI uri;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String relativePath;

        public FlightsRedirectOrDialog(FlightsActionAnalytics c24052d, HttpURI httpURI, String str) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.uri = httpURI;
            this.relativePath = str;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            HttpURI httpURI = this.uri;
            if (httpURI != null) {
                if (httpURI.getValue().length() <= 0) {
                    httpURI = null;
                }
                if (httpURI == null || context == null || flightsLinkLauncher == null) {
                    return;
                }
                flightsLinkLauncher.launchUrl(context, httpURI.getValue(), false, false);
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsRedirectOrDialog)) {
                return false;
            }
            FlightsRedirectOrDialog flightsRedirectOrDialog = (FlightsRedirectOrDialog) other;
            return Intrinsics.m123810e(this.analytics, flightsRedirectOrDialog.analytics) && Intrinsics.m123810e(this.uri, flightsRedirectOrDialog.uri) && Intrinsics.m123810e(this.relativePath, flightsRedirectOrDialog.relativePath);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            HttpURI httpURI = this.uri;
            int iHashCode2 = (iHashCode + (httpURI == null ? 0 : httpURI.hashCode())) * 31;
            String str = this.relativePath;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsRedirectOrDialog(analytics=" + this.analytics + ", uri=" + this.uri + ", relativePath=" + this.relativePath + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0014¨\u0006("}, m122960d2 = {"Le52/c$m;", "Le52/c;", "Le52/d;", "analytics", "Liz2/a;", "uri", "", "relativePath", "<init>", "(Le52/d;Liz2/a;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Liz2/a;", "getUri", "()Liz2/a;", "e", "Ljava/lang/String;", "getRelativePath", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.c$m, reason: from toString */
    public static final /* data */ class FlightsResourceLinkAction extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final HttpURI uri;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String relativePath;

        /* JADX WARN: Multi-variable type inference failed */
        public FlightsResourceLinkAction(FlightsActionAnalytics c24052d, HttpURI httpURI, String str) {
            super(null, 1, 0 == true ? 1 : 0);
            this.analytics = c24052d;
            this.uri = httpURI;
            this.relativePath = str;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            HttpURI httpURI = this.uri;
            if (httpURI != null) {
                if (StringsKt.m130339n0(httpURI.getValue())) {
                    httpURI = null;
                }
                if (httpURI == null || context == null || flightsLinkLauncher == null) {
                    return;
                }
                flightsLinkLauncher.launchUrl(context, httpURI.getValue(), false, false);
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsResourceLinkAction)) {
                return false;
            }
            FlightsResourceLinkAction flightsResourceLinkAction = (FlightsResourceLinkAction) other;
            return Intrinsics.m123810e(this.analytics, flightsResourceLinkAction.analytics) && Intrinsics.m123810e(this.uri, flightsResourceLinkAction.uri) && Intrinsics.m123810e(this.relativePath, flightsResourceLinkAction.relativePath);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            HttpURI httpURI = this.uri;
            int iHashCode2 = (iHashCode + (httpURI == null ? 0 : httpURI.hashCode())) * 31;
            String str = this.relativePath;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsResourceLinkAction(analytics=" + this.analytics + ", uri=" + this.uri + ", relativePath=" + this.relativePath + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Le52/c$n;", "Le52/c;", "Le52/d;", "analytics", "Llq/hf$a;", "flightsJourneySearchCriteria", "<init>", "(Le52/d;Llq/hf$a;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/hf$a;", "getFlightsJourneySearchCriteria", "()Llq/hf$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$n, reason: from toString */
    public static final /* data */ class FlightsSearchCriteriaChange extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsSearchCriteriaChangeAction.SearchCriteria flightsJourneySearchCriteria;

        public FlightsSearchCriteriaChange(FlightsActionAnalytics c24052d, FlightsSearchCriteriaChangeAction.SearchCriteria searchCriteria) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsJourneySearchCriteria = searchCriteria;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<FlightsSearchCriteriaChange, Context, Unit> function2M70902l;
            if (context == null || onAction == null || (function2M70902l = onAction.m70902l()) == null) {
                return;
            }
            function2M70902l.invoke(this, context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSearchCriteriaChange)) {
                return false;
            }
            FlightsSearchCriteriaChange flightsSearchCriteriaChange = (FlightsSearchCriteriaChange) other;
            return Intrinsics.m123810e(this.analytics, flightsSearchCriteriaChange.analytics) && Intrinsics.m123810e(this.flightsJourneySearchCriteria, flightsSearchCriteriaChange.flightsJourneySearchCriteria);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsSearchCriteriaChangeAction.SearchCriteria searchCriteria = this.flightsJourneySearchCriteria;
            return iHashCode + (searchCriteria != null ? searchCriteria.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSearchCriteriaChange(analytics=" + this.analytics + ", flightsJourneySearchCriteria=" + this.flightsJourneySearchCriteria + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b!\u00100¨\u00061"}, m122960d2 = {"Le52/c$o;", "Le52/c;", "Le52/d;", "analytics", "Llq/lf;", "flightsSelectionAction", "Lmd0/c81;", "lastSelectedOfferToken", "", "legIndex", "Lmd0/f81;", "fareUpgradeCardType", "<init>", "(Le52/d;Llq/lf;Lmd0/c81;Ljava/lang/Integer;Lmd0/f81;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/lf;", "()Llq/lf;", "e", "Lmd0/c81;", "()Lmd0/c81;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "Lmd0/f81;", "()Lmd0/f81;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$o, reason: from toString */
    public static final /* data */ class FlightsSelectionAction extends AbstractC24049c {

        /* renamed from: h */
        public static final int f84853h = 8;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsSelectionActionFragment flightsSelectionAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Integer legIndex;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final f81 fareUpgradeCardType;

        public /* synthetic */ FlightsSelectionAction(FlightsActionAnalytics c24052d, FlightsSelectionActionFragment flightsSelectionActionFragment, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, Integer num, f81 f81Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(c24052d, flightsSelectionActionFragment, (i14 & 4) != 0 ? null : flightsOneClickFareLastSelectedTokensInput, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? null : f81Var);
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<FlightsSelectionAction, Context, Unit> function2M70894d;
            if (context == null || onAction == null || (function2M70894d = onAction.m70894d()) == null) {
                return;
            }
            function2M70894d.invoke(this, context);
        }

        /* renamed from: c, reason: from getter */
        public final f81 getFareUpgradeCardType() {
            return this.fareUpgradeCardType;
        }

        /* renamed from: d, reason: from getter */
        public final FlightsSelectionActionFragment getFlightsSelectionAction() {
            return this.flightsSelectionAction;
        }

        /* renamed from: e, reason: from getter */
        public final FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
            return this.lastSelectedOfferToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsSelectionAction)) {
                return false;
            }
            FlightsSelectionAction flightsSelectionAction = (FlightsSelectionAction) other;
            return Intrinsics.m123810e(this.analytics, flightsSelectionAction.analytics) && Intrinsics.m123810e(this.flightsSelectionAction, flightsSelectionAction.flightsSelectionAction) && Intrinsics.m123810e(this.lastSelectedOfferToken, flightsSelectionAction.lastSelectedOfferToken) && Intrinsics.m123810e(this.legIndex, flightsSelectionAction.legIndex) && this.fareUpgradeCardType == flightsSelectionAction.fareUpgradeCardType;
        }

        /* renamed from: f, reason: from getter */
        public final Integer getLegIndex() {
            return this.legIndex;
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsSelectionActionFragment flightsSelectionActionFragment = this.flightsSelectionAction;
            int iHashCode2 = (iHashCode + (flightsSelectionActionFragment == null ? 0 : flightsSelectionActionFragment.hashCode())) * 31;
            FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput = this.lastSelectedOfferToken;
            int iHashCode3 = (iHashCode2 + (flightsOneClickFareLastSelectedTokensInput == null ? 0 : flightsOneClickFareLastSelectedTokensInput.hashCode())) * 31;
            Integer num = this.legIndex;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            f81 f81Var = this.fareUpgradeCardType;
            return iHashCode4 + (f81Var != null ? f81Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsSelectionAction(analytics=" + this.analytics + ", flightsSelectionAction=" + this.flightsSelectionAction + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ", legIndex=" + this.legIndex + ", fareUpgradeCardType=" + this.fareUpgradeCardType + ")";
        }

        public FlightsSelectionAction(FlightsActionAnalytics c24052d, FlightsSelectionActionFragment flightsSelectionActionFragment, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, Integer num, f81 f81Var) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsSelectionAction = flightsSelectionActionFragment;
            this.lastSelectedOfferToken = flightsOneClickFareLastSelectedTokensInput;
            this.legIndex = num;
            this.fareUpgradeCardType = f81Var;
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$p;", "Le52/c;", "Le52/d;", "analytics", "Lc32/d;", "toastData", "<init>", "(Le52/d;Lc32/d;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lc32/d;", "()Lc32/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$p, reason: from toString */
    public static final /* data */ class FlightsToastAction extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsToastData toastData;

        public FlightsToastAction(FlightsActionAnalytics c24052d, FlightsToastData flightsToastData) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.toastData = flightsToastData;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<FlightsToastAction, Unit> function1M70904n;
            if (onAction == null || (function1M70904n = onAction.m70904n()) == null) {
                return;
            }
            function1M70904n.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsToastData getToastData() {
            return this.toastData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsToastAction)) {
                return false;
            }
            FlightsToastAction flightsToastAction = (FlightsToastAction) other;
            return Intrinsics.m123810e(this.analytics, flightsToastAction.analytics) && Intrinsics.m123810e(this.toastData, flightsToastAction.toastData);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsToastData flightsToastData = this.toastData;
            return iHashCode + (flightsToastData != null ? flightsToastData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlightsToastAction(analytics=" + this.analytics + ", toastData=" + this.toastData + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Le52/c$q;", "Le52/c;", "Le52/d;", "analytics", "Lmd0/uq4;", "target", "Lke/p4;", "uri", "<init>", "(Le52/d;Lmd0/uq4;Lke/p4;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Lmd0/uq4;", "getTarget", "()Lmd0/uq4;", "e", "Lke/p4;", "getUri", "()Lke/p4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.c$q, reason: from toString */
    public static final /* data */ class LinkAction extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final uq4 target;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* compiled from: FlightsAction.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: e52.c$q$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f84864a;

            static {
                int[] iArr = new int[uq4.values().length];
                try {
                    iArr[uq4.f202406g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f84864a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkAction(FlightsActionAnalytics c24052d, uq4 uq4Var, @NotNull Uri uri) {
            super(c24052d, null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.analytics = c24052d;
            this.target = uq4Var;
            this.uri = uri;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            uq4 uq4Var = this.target;
            boolean z14 = (uq4Var == null ? -1 : a.f84864a[uq4Var.ordinal()]) == 1;
            Uri uri = this.uri;
            if (!(uri.getValue().length() > 0)) {
                uri = null;
            }
            if (uri == null || context == null || flightsLinkLauncher == null) {
                return;
            }
            flightsLinkLauncher.launchUrl(context, uri.getValue(), z14, false);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkAction)) {
                return false;
            }
            LinkAction linkAction = (LinkAction) other;
            return Intrinsics.m123810e(this.analytics, linkAction.analytics) && this.target == linkAction.target && Intrinsics.m123810e(this.uri, linkAction.uri);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            uq4 uq4Var = this.target;
            return ((iHashCode + (uq4Var != null ? uq4Var.hashCode() : 0)) * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkAction(analytics=" + this.analytics + ", target=" + this.target + ", uri=" + this.uri + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$r;", "Le52/c;", "Le52/d;", "analytics", "Llq/eg;", "multiItemSelectProducts", "<init>", "(Le52/d;Llq/eg;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/eg;", "()Llq/eg;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$r, reason: from toString */
    public static final /* data */ class MultiItemSelectProducts extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final p415lq.MultiItemSelectProducts multiItemSelectProducts;

        public MultiItemSelectProducts(FlightsActionAnalytics c24052d, p415lq.MultiItemSelectProducts multiItemSelectProducts) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.multiItemSelectProducts = multiItemSelectProducts;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function2<MultiItemSelectProducts, Context, Unit> function2M70905o;
            if (context == null || onAction == null || (function2M70905o = onAction.m70905o()) == null) {
                return;
            }
            function2M70905o.invoke(this, context);
        }

        /* renamed from: c, reason: from getter */
        public final p415lq.MultiItemSelectProducts getMultiItemSelectProducts() {
            return this.multiItemSelectProducts;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiItemSelectProducts)) {
                return false;
            }
            MultiItemSelectProducts multiItemSelectProducts = (MultiItemSelectProducts) other;
            return Intrinsics.m123810e(this.analytics, multiItemSelectProducts.analytics) && Intrinsics.m123810e(this.multiItemSelectProducts, multiItemSelectProducts.multiItemSelectProducts);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            p415lq.MultiItemSelectProducts multiItemSelectProducts = this.multiItemSelectProducts;
            return iHashCode + (multiItemSelectProducts != null ? multiItemSelectProducts.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MultiItemSelectProducts(analytics=" + this.analytics + ", multiItemSelectProducts=" + this.multiItemSelectProducts + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Le52/c$s;", "Le52/c;", "Le52/d;", "analytics", "<init>", "(Le52/d;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$s, reason: from toString */
    public static final /* data */ class PriceSummaryDetailsClick extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        public PriceSummaryDetailsClick(FlightsActionAnalytics c24052d) {
            super(c24052d, null);
            this.analytics = c24052d;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<PriceSummaryDetailsClick, Unit> function1M70898h;
            if (onAction == null || (function1M70898h = onAction.m70898h()) == null) {
                return;
            }
            function1M70898h.invoke(this);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceSummaryDetailsClick) && Intrinsics.m123810e(this.analytics, ((PriceSummaryDetailsClick) other).analytics);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            if (c24052d == null) {
                return 0;
            }
            return c24052d.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummaryDetailsClick(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: FlightsAction.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, m122960d2 = {"Le52/c$t;", "Le52/c;", "Le52/d;", "analytics", "Llq/a5;", "flightsDialogFragment", "<init>", "(Le52/d;Llq/a5;)V", "Landroid/content/Context;", "context", "Le52/e1;", "flightsLinkLauncher", "Le52/i;", "onAction", "", "b", "(Landroid/content/Context;Le52/e1;Le52/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le52/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le52/d;", "d", "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.c$t, reason: from toString */
    public static final /* data */ class SkipToCheckoutClick extends AbstractC24049c {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsActionAnalytics analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsDialogFragment flightsDialogFragment;

        public SkipToCheckoutClick(FlightsActionAnalytics c24052d, FlightsDialogFragment flightsDialogFragment) {
            super(c24052d, null);
            this.analytics = c24052d;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: a, reason: from getter */
        public FlightsActionAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // e52.AbstractC24049c
        /* renamed from: b */
        public void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction) {
            Function1<SkipToCheckoutClick, Unit> function1M70907q;
            if (onAction == null || (function1M70907q = onAction.m70907q()) == null) {
                return;
            }
            function1M70907q.invoke(this);
        }

        /* renamed from: c, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkipToCheckoutClick)) {
                return false;
            }
            SkipToCheckoutClick skipToCheckoutClick = (SkipToCheckoutClick) other;
            return Intrinsics.m123810e(this.analytics, skipToCheckoutClick.analytics) && Intrinsics.m123810e(this.flightsDialogFragment, skipToCheckoutClick.flightsDialogFragment);
        }

        public int hashCode() {
            FlightsActionAnalytics c24052d = this.analytics;
            int iHashCode = (c24052d == null ? 0 : c24052d.hashCode()) * 31;
            FlightsDialogFragment flightsDialogFragment = this.flightsDialogFragment;
            return iHashCode + (flightsDialogFragment != null ? flightsDialogFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SkipToCheckoutClick(analytics=" + this.analytics + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    public /* synthetic */ AbstractC24049c(FlightsActionAnalytics c24052d, DefaultConstructorMarker defaultConstructorMarker) {
        this(c24052d);
    }

    /* renamed from: a, reason: from getter */
    public FlightsActionAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public abstract void mo70839b(Context context, InterfaceC24057e1 flightsLinkLauncher, FlightsActionHandlerOnActionData onAction);

    public AbstractC24049c(FlightsActionAnalytics c24052d) {
        this.analytics = c24052d;
    }

    public /* synthetic */ AbstractC24049c(FlightsActionAnalytics c24052d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c24052d, null);
    }
}
