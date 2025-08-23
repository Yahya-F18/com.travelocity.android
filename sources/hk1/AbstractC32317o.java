package hk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesMenu;

/* compiled from: MenuActions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lhk1/o;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lhk1/o$a;", "Lhk1/o$b;", "Lhk1/o$c;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk1.o */
/* loaded from: classes18.dex */
public abstract class AbstractC32317o {

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk1/o$a;", "Lhk1/o;", "Lkc/d3;", "buttonAction", "<init>", "(Lkc/d3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/d3;", "()Lkc/d3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.o$a, reason: from toString */
    public static final /* data */ class HeaderButtonClick extends AbstractC32317o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButtonAction buttonAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderButtonClick(@NotNull AffiliatesButtonAction buttonAction) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
            this.buttonAction = buttonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButtonAction getButtonAction() {
            return this.buttonAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HeaderButtonClick) && Intrinsics.m123810e(this.buttonAction, ((HeaderButtonClick) other).buttonAction);
        }

        public int hashCode() {
            return this.buttonAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeaderButtonClick(buttonAction=" + this.buttonAction + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk1/o$b;", "Lhk1/o;", "Lkc/d3;", "buttonAction", "<init>", "(Lkc/d3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/d3;", "()Lkc/d3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.o$b, reason: from toString */
    public static final /* data */ class MenuButtonClick extends AbstractC32317o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButtonAction buttonAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuButtonClick(@NotNull AffiliatesButtonAction buttonAction) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
            this.buttonAction = buttonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButtonAction getButtonAction() {
            return this.buttonAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenuButtonClick) && Intrinsics.m123810e(this.buttonAction, ((MenuButtonClick) other).buttonAction);
        }

        public int hashCode() {
            return this.buttonAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenuButtonClick(buttonAction=" + this.buttonAction + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk1/o$c;", "Lhk1/o;", "Lkc/oi$b;", "item", "<init>", "(Lkc/oi$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/oi$b;", "()Lkc/oi$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.o$c, reason: from toString */
    public static final /* data */ class MenuItemClick extends AbstractC32317o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesMenu.Item item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuItemClick(@NotNull AffiliatesMenu.Item item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesMenu.Item getItem() {
            return this.item;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MenuItemClick) && Intrinsics.m123810e(this.item, ((MenuItemClick) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        @NotNull
        public String toString() {
            return "MenuItemClick(item=" + this.item + ")";
        }
    }

    public /* synthetic */ AbstractC32317o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC32317o() {
    }
}
