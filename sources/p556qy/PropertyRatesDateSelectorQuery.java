package p556qy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DateRangeInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66828t1;
import p588ry.C66836v1;
import qa.InterfaceC62145g;
import sy.PropertyRatesDateSelectorData;
import uy.C76800l;

/* compiled from: PropertyRatesDateSelectorQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\f¨\u0006/"}, m122960d2 = {"Lqy/l;", "Lma/y0;", "Lqy/l$b;", "Lmd0/u40;", "context", "Lmd0/lc0;", "dateRange", "", "eid", "<init>", "(Lmd0/u40;Lmd0/lc0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/lc0;", "()Lmd0/lc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.l, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyRatesDateSelectorQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f252857e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateRangeInput dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eid;

    /* compiled from: PropertyRatesDateSelectorQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/l$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197322a() {
            return "query PropertyRatesDateSelector($context: ContextInput!, $dateRange: DateRangeInput!, $eid: ID!) { propertyRatesDateSelector(context: $context, dateRange: $dateRange, eid: $eid) { __typename ...propertyRatesDateSelectorData } }  fragment propertyCalendarRate on PropertyCalendarRate { date { day month year } displayPrice accessibilityLabel theme }  fragment propertyRatesDateSelectorData on PropertyRatesDateSelector { analyticsPayloads { eventName payload } configuration { currentDate { day month year } beginDate { day month year } endDate { day month year } stayConstraints { maximumStayInDays } } days { __typename ...propertyCalendarRate } disclaimer { value } validationMessage }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertyRatesDateSelectorQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/l$b;", "Lma/y0$a;", "Lqy/l$c;", "propertyRatesDateSelector", "<init>", "(Lqy/l$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/l$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/l$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.l$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyRatesDateSelector propertyRatesDateSelector;

        public Data(@NotNull PropertyRatesDateSelector propertyRatesDateSelector) {
            Intrinsics.checkNotNullParameter(propertyRatesDateSelector, "propertyRatesDateSelector");
            this.propertyRatesDateSelector = propertyRatesDateSelector;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyRatesDateSelector getPropertyRatesDateSelector() {
            return this.propertyRatesDateSelector;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyRatesDateSelector, ((Data) other).propertyRatesDateSelector);
        }

        public int hashCode() {
            return this.propertyRatesDateSelector.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyRatesDateSelector=" + this.propertyRatesDateSelector + ")";
        }
    }

    /* compiled from: PropertyRatesDateSelectorQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/l$c;", "", "", "__typename", "Lsy/fn;", "propertyRatesDateSelectorData", "<init>", "(Ljava/lang/String;Lsy/fn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/fn;", "()Lsy/fn;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.l$c, reason: from toString */
    public static final /* data */ class PropertyRatesDateSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyRatesDateSelectorData propertyRatesDateSelectorData;

        public PropertyRatesDateSelector(@NotNull String __typename, @NotNull PropertyRatesDateSelectorData propertyRatesDateSelectorData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyRatesDateSelectorData, "propertyRatesDateSelectorData");
            this.__typename = __typename;
            this.propertyRatesDateSelectorData = propertyRatesDateSelectorData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyRatesDateSelectorData getPropertyRatesDateSelectorData() {
            return this.propertyRatesDateSelectorData;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyRatesDateSelector)) {
                return false;
            }
            PropertyRatesDateSelector propertyRatesDateSelector = (PropertyRatesDateSelector) other;
            return Intrinsics.m123810e(this.__typename, propertyRatesDateSelector.__typename) && Intrinsics.m123810e(this.propertyRatesDateSelectorData, propertyRatesDateSelector.propertyRatesDateSelectorData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyRatesDateSelectorData.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyRatesDateSelector(__typename=" + this.__typename + ", propertyRatesDateSelectorData=" + this.propertyRatesDateSelectorData + ")";
        }
    }

    public PropertyRatesDateSelectorQuery(@NotNull ContextInput context, @NotNull DateRangeInput dateRange, @NotNull String eid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(eid, "eid");
        this.context = context;
        this.dateRange = dateRange;
        this.eid = eid;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66828t1.f267646a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateRangeInput getDateRange() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEid() {
        return this.eid;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197322a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRatesDateSelectorQuery)) {
            return false;
        }
        PropertyRatesDateSelectorQuery propertyRatesDateSelectorQuery = (PropertyRatesDateSelectorQuery) other;
        return Intrinsics.m123810e(this.context, propertyRatesDateSelectorQuery.context) && Intrinsics.m123810e(this.dateRange, propertyRatesDateSelectorQuery.dateRange) && Intrinsics.m123810e(this.eid, propertyRatesDateSelectorQuery.eid);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.dateRange.hashCode()) * 31) + this.eid.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "02ee400f3536f6f5057fa0ba3b1ccbbf8ffa966df4cccb19cbe1eaf3e3c38bc8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertyRatesDateSelector";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76800l.f311604a.m240598a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66836v1.f267666a.m209561a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertyRatesDateSelectorQuery(context=" + this.context + ", dateRange=" + this.dateRange + ", eid=" + this.eid + ")";
    }
}
