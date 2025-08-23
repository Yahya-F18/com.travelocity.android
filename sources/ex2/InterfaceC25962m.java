package ex2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd0.TripsLocationTypeaheadQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInternalAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lex2/m;", "", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lex2/m$a;", "Lex2/m$b;", "Lex2/m$c;", "Lex2/m$d;", "Lex2/m$e;", "Lex2/m$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex2.m */
/* loaded from: classes2.dex */
public interface InterfaceC25962m {

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lex2/m$a;", "Lex2/m;", "Lkotlin/Function1;", "Lex2/k;", "", "eventHandler", "Lkotlin/Function0;", "hideTypeAhead", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$a, reason: from toString */
    public static final /* data */ class OnMyLocationClicked implements InterfaceC25962m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<AbstractC25960k, Unit> eventHandler;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> hideTypeAhead;

        /* JADX WARN: Multi-variable type inference failed */
        public OnMyLocationClicked(@NotNull Function1<? super AbstractC25960k, Unit> eventHandler, @NotNull Function0<Unit> hideTypeAhead) {
            Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
            Intrinsics.checkNotNullParameter(hideTypeAhead, "hideTypeAhead");
            this.eventHandler = eventHandler;
            this.hideTypeAhead = hideTypeAhead;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<AbstractC25960k, Unit> m76904a() {
            return this.eventHandler;
        }

        @NotNull
        /* renamed from: b */
        public final Function0<Unit> m76905b() {
            return this.hideTypeAhead;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMyLocationClicked)) {
                return false;
            }
            OnMyLocationClicked onMyLocationClicked = (OnMyLocationClicked) other;
            return Intrinsics.m123810e(this.eventHandler, onMyLocationClicked.eventHandler) && Intrinsics.m123810e(this.hideTypeAhead, onMyLocationClicked.hideTypeAhead);
        }

        public int hashCode() {
            return (this.eventHandler.hashCode() * 31) + this.hideTypeAhead.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMyLocationClicked(eventHandler=" + this.eventHandler + ", hideTypeAhead=" + this.hideTypeAhead + ")";
        }
    }

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lex2/m$b;", "Lex2/m;", "Lkotlin/Function1;", "Lex2/k;", "", "eventHandler", "Lkotlin/Function0;", "hideTypeAhead", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$b, reason: from toString */
    public static final /* data */ class OnTypeaheadDismissed implements InterfaceC25962m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<AbstractC25960k, Unit> eventHandler;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> hideTypeAhead;

        /* JADX WARN: Multi-variable type inference failed */
        public OnTypeaheadDismissed(@NotNull Function1<? super AbstractC25960k, Unit> eventHandler, @NotNull Function0<Unit> hideTypeAhead) {
            Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
            Intrinsics.checkNotNullParameter(hideTypeAhead, "hideTypeAhead");
            this.eventHandler = eventHandler;
            this.hideTypeAhead = hideTypeAhead;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<AbstractC25960k, Unit> m76906a() {
            return this.eventHandler;
        }

        @NotNull
        /* renamed from: b */
        public final Function0<Unit> m76907b() {
            return this.hideTypeAhead;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTypeaheadDismissed)) {
                return false;
            }
            OnTypeaheadDismissed onTypeaheadDismissed = (OnTypeaheadDismissed) other;
            return Intrinsics.m123810e(this.eventHandler, onTypeaheadDismissed.eventHandler) && Intrinsics.m123810e(this.hideTypeAhead, onTypeaheadDismissed.hideTypeAhead);
        }

        public int hashCode() {
            return (this.eventHandler.hashCode() * 31) + this.hideTypeAhead.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTypeaheadDismissed(eventHandler=" + this.eventHandler + ", hideTypeAhead=" + this.hideTypeAhead + ")";
        }
    }

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lex2/m$c;", "Lex2/m;", "", "input", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$c, reason: from toString */
    public static final /* data */ class OnTypeaheadInputChanged implements InterfaceC25962m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String input;

        public OnTypeaheadInputChanged(@NotNull String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTypeaheadInputChanged) && Intrinsics.m123810e(this.input, ((OnTypeaheadInputChanged) other).input);
        }

        public int hashCode() {
            return this.input.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTypeaheadInputChanged(input=" + this.input + ")";
        }
    }

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lex2/m$d;", "Lex2/m;", "Lod3/c;", "typeaheadBasicItem", "Lkotlin/Function1;", "Lex2/k;", "", "eventHandler", "Lkotlin/Function0;", "hideTypeAhead", "<init>", "(Lod3/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lod3/c;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$d, reason: from toString */
    public static final /* data */ class OnTypeaheadItemClick implements InterfaceC25962m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC57374c typeaheadBasicItem;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<AbstractC25960k, Unit> eventHandler;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> hideTypeAhead;

        /* JADX WARN: Multi-variable type inference failed */
        public OnTypeaheadItemClick(@NotNull InterfaceC57374c typeaheadBasicItem, @NotNull Function1<? super AbstractC25960k, Unit> eventHandler, @NotNull Function0<Unit> hideTypeAhead) {
            Intrinsics.checkNotNullParameter(typeaheadBasicItem, "typeaheadBasicItem");
            Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
            Intrinsics.checkNotNullParameter(hideTypeAhead, "hideTypeAhead");
            this.typeaheadBasicItem = typeaheadBasicItem;
            this.eventHandler = eventHandler;
            this.hideTypeAhead = hideTypeAhead;
        }

        @NotNull
        /* renamed from: a */
        public final Function1<AbstractC25960k, Unit> m76909a() {
            return this.eventHandler;
        }

        @NotNull
        /* renamed from: b */
        public final Function0<Unit> m76910b() {
            return this.hideTypeAhead;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final InterfaceC57374c getTypeaheadBasicItem() {
            return this.typeaheadBasicItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTypeaheadItemClick)) {
                return false;
            }
            OnTypeaheadItemClick onTypeaheadItemClick = (OnTypeaheadItemClick) other;
            return Intrinsics.m123810e(this.typeaheadBasicItem, onTypeaheadItemClick.typeaheadBasicItem) && Intrinsics.m123810e(this.eventHandler, onTypeaheadItemClick.eventHandler) && Intrinsics.m123810e(this.hideTypeAhead, onTypeaheadItemClick.hideTypeAhead);
        }

        public int hashCode() {
            return (((this.typeaheadBasicItem.hashCode() * 31) + this.eventHandler.hashCode()) * 31) + this.hideTypeAhead.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTypeaheadItemClick(typeaheadBasicItem=" + this.typeaheadBasicItem + ", eventHandler=" + this.eventHandler + ", hideTypeAhead=" + this.hideTypeAhead + ")";
        }
    }

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lex2/m$e;", "Lex2/m;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$e */
    public static final /* data */ class e implements InterfaceC25962m {

        /* renamed from: a */
        @NotNull
        public static final e f93995a = new e();

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 1342458710;
        }

        @NotNull
        public String toString() {
            return "OnTypeaheadOpened";
        }
    }

    /* compiled from: TypeaheadInternalAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lex2/m$f;", "Lex2/m;", "Ljd0/a$f;", "typeaheadData", "<init>", "(Ljd0/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd0/a$f;", "()Ljd0/a$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex2.m$f, reason: from toString */
    public static final /* data */ class OnTypeaheadResponseReceived implements InterfaceC25962m {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final TripsLocationTypeaheadQuery.TripsLocationTypeahead typeaheadData;

        public OnTypeaheadResponseReceived(TripsLocationTypeaheadQuery.TripsLocationTypeahead tripsLocationTypeahead) {
            this.typeaheadData = tripsLocationTypeahead;
        }

        /* renamed from: a, reason: from getter */
        public final TripsLocationTypeaheadQuery.TripsLocationTypeahead getTypeaheadData() {
            return this.typeaheadData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTypeaheadResponseReceived) && Intrinsics.m123810e(this.typeaheadData, ((OnTypeaheadResponseReceived) other).typeaheadData);
        }

        public int hashCode() {
            TripsLocationTypeaheadQuery.TripsLocationTypeahead tripsLocationTypeahead = this.typeaheadData;
            if (tripsLocationTypeahead == null) {
                return 0;
            }
            return tripsLocationTypeahead.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTypeaheadResponseReceived(typeaheadData=" + this.typeaheadData + ")";
        }
    }
}
