package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import sw3.AbstractC70099b;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import yv2.C86210o;

/* compiled from: TripActionGroupBlock.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R&\u0010\u0017\u001a\u00020\u0005*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;", "context", "", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;)Ljava/lang/String;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "", "getActionGroupContext", "(Ljava/util/Map;)Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;", "actionGroupContext", "ActionGroupContext", "GroupIdentifiers", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripActionGroupBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripActionGroupBlock INSTANCE = new TripActionGroupBlock();

    /* compiled from: TripActionGroupBlock.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0083\b\u0018\u0000 (2\u00020\u0001:\u0002)(B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u001a¨\u0006*"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;", "", "", "groupCategory", "", "Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers;", "groupIdentifiers", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGroupCategory", "Ljava/util/List;", "getGroupIdentifiers", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ActionGroupContext {

        @NotNull
        private final String groupCategory;

        @NotNull
        private final List<GroupIdentifiers> groupIdentifiers;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(TripActionGroupBlock$GroupIdentifiers$$serializer.INSTANCE)};

        /* compiled from: TripActionGroupBlock.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$ActionGroupContext;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ActionGroupContext> serializer() {
                return TripActionGroupBlock$ActionGroupContext$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ActionGroupContext() {
            this((String) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActionGroupContext copy$default(ActionGroupContext actionGroupContext, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionGroupContext.groupCategory;
            }
            if ((i14 & 2) != 0) {
                list = actionGroupContext.groupIdentifiers;
            }
            return actionGroupContext.copy(str, list);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$trips_release(ActionGroupContext self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            if (output.mo196960F(serialDesc, 0) || !Intrinsics.m123810e(self.groupCategory, "")) {
                output.mo196984w(serialDesc, 0, self.groupCategory);
            }
            if (!output.mo196960F(serialDesc, 1) && Intrinsics.m123810e(self.groupIdentifiers, C41063f.m123527n())) {
                return;
            }
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.groupIdentifiers);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getGroupCategory() {
            return this.groupCategory;
        }

        @NotNull
        public final List<GroupIdentifiers> component2() {
            return this.groupIdentifiers;
        }

        @NotNull
        public final ActionGroupContext copy(@NotNull String groupCategory, @NotNull List<GroupIdentifiers> groupIdentifiers) {
            Intrinsics.checkNotNullParameter(groupCategory, "groupCategory");
            Intrinsics.checkNotNullParameter(groupIdentifiers, "groupIdentifiers");
            return new ActionGroupContext(groupCategory, groupIdentifiers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionGroupContext)) {
                return false;
            }
            ActionGroupContext actionGroupContext = (ActionGroupContext) other;
            return Intrinsics.m123810e(this.groupCategory, actionGroupContext.groupCategory) && Intrinsics.m123810e(this.groupIdentifiers, actionGroupContext.groupIdentifiers);
        }

        @NotNull
        public final String getGroupCategory() {
            return this.groupCategory;
        }

        @NotNull
        public final List<GroupIdentifiers> getGroupIdentifiers() {
            return this.groupIdentifiers;
        }

        public int hashCode() {
            return (this.groupCategory.hashCode() * 31) + this.groupIdentifiers.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionGroupContext(groupCategory=" + this.groupCategory + ", groupIdentifiers=" + this.groupIdentifiers + ")";
        }

        public /* synthetic */ ActionGroupContext(int i14, String str, List list, C66281s2 c66281s2) {
            this.groupCategory = (i14 & 1) == 0 ? "" : str;
            if ((i14 & 2) == 0) {
                this.groupIdentifiers = C41063f.m123527n();
            } else {
                this.groupIdentifiers = list;
            }
        }

        public ActionGroupContext(@NotNull String groupCategory, @NotNull List<GroupIdentifiers> groupIdentifiers) {
            Intrinsics.checkNotNullParameter(groupCategory, "groupCategory");
            Intrinsics.checkNotNullParameter(groupIdentifiers, "groupIdentifiers");
            this.groupCategory = groupCategory;
            this.groupIdentifiers = groupIdentifiers;
        }

        public /* synthetic */ ActionGroupContext(String str, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? C41063f.m123527n() : list);
        }
    }

    /* compiled from: TripActionGroupBlock.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0083\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0016¨\u0006&"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "getValue", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class GroupIdentifiers {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String key;

        @NotNull
        private final String value;

        /* compiled from: TripActionGroupBlock.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/template/block/catalog/TripActionGroupBlock$GroupIdentifiers;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<GroupIdentifiers> serializer() {
                return TripActionGroupBlock$GroupIdentifiers$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ GroupIdentifiers(int i14, String str, String str2, C66281s2 c66281s2) {
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripActionGroupBlock$GroupIdentifiers$$serializer.INSTANCE.getDescriptor());
            }
            this.key = str;
            this.value = str2;
        }

        public static /* synthetic */ GroupIdentifiers copy$default(GroupIdentifiers groupIdentifiers, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = groupIdentifiers.key;
            }
            if ((i14 & 2) != 0) {
                str2 = groupIdentifiers.value;
            }
            return groupIdentifiers.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$trips_release(GroupIdentifiers self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            output.mo196984w(serialDesc, 0, self.key);
            output.mo196984w(serialDesc, 1, self.value);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final GroupIdentifiers copy(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return new GroupIdentifiers(key, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupIdentifiers)) {
                return false;
            }
            GroupIdentifiers groupIdentifiers = (GroupIdentifiers) other;
            return Intrinsics.m123810e(this.key, groupIdentifiers.key) && Intrinsics.m123810e(this.value, groupIdentifiers.value);
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroupIdentifiers(key=" + this.key + ", value=" + this.value + ")";
        }

        public GroupIdentifiers(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }
    }

    private TripActionGroupBlock() {
        super(TripsTemplateBlockType.TRIP_ACTION_GROUP_BLOCK.getType());
    }

    private final ActionGroupContext getActionGroupContext(Map<String, String> map) {
        if (map == null) {
            map = C41077t.m123590j();
        }
        String str = map.get("actionGroupContext");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        if (str == null) {
            str = "{}";
        }
        companion.getSerializersModule();
        return (ActionGroupContext) companion.mo175548b(ActionGroupContext.INSTANCE.serializer(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$5$lambda$4(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$9$lambda$8(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    private final String viewModelKey(TripsViewArgs tripsViewArgs, ActionGroupContext actionGroupContext) {
        String str;
        String blockId = getBlockId();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        String tripItemId = TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs);
        if (tripItemId != null) {
            str = "_" + tripItemId;
        } else {
            str = null;
        }
        return blockId + "_" + tripId + str + "_" + actionGroupContext.getGroupCategory() + "_" + CollectionsKt.m123302E0(actionGroupContext.getGroupIdentifiers(), "_", null, null, 0, null, null, 62, null);
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-579651969);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-579651969, i14, -1, "com.expedia.trips.template.block.catalog.TripActionGroupBlock.compose (TripActionGroupBlock.kt:31)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs) {
                    break;
                }
            }
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) (next instanceof TripsViewArgs ? next : null);
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(635721267);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            TripActionGroupBlock tripActionGroupBlock = INSTANCE;
            objMo12199O = tripActionGroupBlock.viewModelKey(tripsViewArgs, tripActionGroupBlock.getActionGroupContext(component.getConfig()));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C86210o.m270663z(C1998d1.m7352o(C78237t.m245749c(Modifier.INSTANCE), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 7, null), (String) objMo12199O, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, (AbstractC78634e.f322198a << 6) | 48, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(1347682641);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1347682641, i14, -1, "com.expedia.trips.template.block.catalog.TripActionGroupBlock.prefetch (TripActionGroupBlock.kt:44)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TripsViewArgs) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) (next instanceof TripsViewArgs ? next : null);
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        interfaceC3048a.mo12271u(1510731964);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            TripActionGroupBlock tripActionGroupBlock = INSTANCE;
            objMo12199O = tripActionGroupBlock.viewModelKey(tripsViewArgs, tripActionGroupBlock.getActionGroupContext(component.getConfig()));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        String groupCategory = getActionGroupContext(component.getConfig()).getGroupCategory();
        List<GroupIdentifiers> groupIdentifiers = getActionGroupContext(component.getConfig()).getGroupIdentifiers();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(groupIdentifiers, 10)), 16));
        for (GroupIdentifiers groupIdentifiers2 : groupIdentifiers) {
            linkedHashMap.put(groupIdentifiers2.getKey(), groupIdentifiers2.getValue());
        }
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        EnumC81214a enumC81214a = EnumC81214a.f335356f;
        EnumC76865f enumC76865f = EnumC76865f.f311916h;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
        interfaceC3048a.mo12271u(1510752039);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripActionGroupBlock.prefetch$lambda$5$lambda$4(tripsTemplateLoadingStateProvider, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function0 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1510757175);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripActionGroupBlock.prefetch$lambda$7$lambda$6(tripsTemplateLoadingStateProvider, str, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function0 function02 = (Function0) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1510754296);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripActionGroupBlock.prefetch$lambda$9$lambda$8(onError, component, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C86210o.m270657t(null, str, groupCategory, linkedHashMap, refreshKey, enumC81214a, enumC76865f, batching, function0, function02, (Function0) objMo12199O4, interfaceC3048a, (AbstractC78634e.f322198a << 21) | 1769520, 0, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
