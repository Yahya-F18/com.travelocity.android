package com.expedia.trips.template;

import android.os.Bundle;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.sdui.bottomSheet.AbstractTripsDrawerFragmentKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateViewFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections;", "", "<init>", "()V", "TripsFragmentToFullScreenDialogFragment", "TripsFragmentToComposableDrawer", "TripsFragmentToTripsMaps", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsTemplateViewFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TripsTemplateViewFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ=\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$Companion;", "", "<init>", "()V", "", TypeaheadConstants.RESPONSE_FORMAT, "Li7/w;", "tripsFragmentToFullScreenDialogFragment", "(Ljava/lang/String;)Li7/w;", AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER, "tripsFragmentToComposableDrawer", "", C20311h.a.f69492b, C20311h.a.f69493c, "", "zoom", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "tripsFragmentToTripsMaps", "(FFILjava/lang/String;Ljava/lang/String;)Li7/w;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w tripsFragmentToTripsMaps$default(Companion companion, float f14, float f15, int i14, String str, String str2, int i15, Object obj) {
            if ((i15 & 8) != 0) {
                str = null;
            }
            if ((i15 & 16) != 0) {
                str2 = null;
            }
            return companion.tripsFragmentToTripsMaps(f14, f15, i14, str, str2);
        }

        @NotNull
        public final InterfaceC33754w tripsFragmentToComposableDrawer(@NotNull String tripsDrawerArguments) {
            Intrinsics.checkNotNullParameter(tripsDrawerArguments, "tripsDrawerArguments");
            return new TripsFragmentToComposableDrawer(tripsDrawerArguments);
        }

        @NotNull
        public final InterfaceC33754w tripsFragmentToFullScreenDialogFragment(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            return new TripsFragmentToFullScreenDialogFragment(json);
        }

        @NotNull
        public final InterfaceC33754w tripsFragmentToTripsMaps(float latitude, float longitude, int zoom, String title, String subtitle) {
            return new TripsFragmentToTripsMaps(latitude, longitude, zoom, title, subtitle);
        }

        private Companion() {
        }
    }

    /* compiled from: TripsTemplateViewFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToComposableDrawer;", "Li7/w;", "", AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToComposableDrawer;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripsDrawerArguments", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TripsFragmentToComposableDrawer implements InterfaceC33754w {
        private final int actionId;

        @NotNull
        private final String tripsDrawerArguments;

        public TripsFragmentToComposableDrawer(@NotNull String tripsDrawerArguments) {
            Intrinsics.checkNotNullParameter(tripsDrawerArguments, "tripsDrawerArguments");
            this.tripsDrawerArguments = tripsDrawerArguments;
            this.actionId = C9867R.id.trips_fragment_to_composable_drawer;
        }

        public static /* synthetic */ TripsFragmentToComposableDrawer copy$default(TripsFragmentToComposableDrawer tripsFragmentToComposableDrawer, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsFragmentToComposableDrawer.tripsDrawerArguments;
            }
            return tripsFragmentToComposableDrawer.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripsDrawerArguments() {
            return this.tripsDrawerArguments;
        }

        @NotNull
        public final TripsFragmentToComposableDrawer copy(@NotNull String tripsDrawerArguments) {
            Intrinsics.checkNotNullParameter(tripsDrawerArguments, "tripsDrawerArguments");
            return new TripsFragmentToComposableDrawer(tripsDrawerArguments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsFragmentToComposableDrawer) && Intrinsics.m123810e(this.tripsDrawerArguments, ((TripsFragmentToComposableDrawer) other).tripsDrawerArguments);
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString(AbstractTripsDrawerFragmentKt.KEY_TRIPS_DRAWER, this.tripsDrawerArguments);
            return bundle;
        }

        @NotNull
        public final String getTripsDrawerArguments() {
            return this.tripsDrawerArguments;
        }

        public int hashCode() {
            return this.tripsDrawerArguments.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsFragmentToComposableDrawer(tripsDrawerArguments=" + this.tripsDrawerArguments + ")";
        }
    }

    /* compiled from: TripsTemplateViewFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToFullScreenDialogFragment;", "Li7/w;", "", TypeaheadConstants.RESPONSE_FORMAT, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToFullScreenDialogFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJson", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TripsFragmentToFullScreenDialogFragment implements InterfaceC33754w {
        private final int actionId;

        @NotNull
        private final String json;

        public TripsFragmentToFullScreenDialogFragment(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            this.json = json;
            this.actionId = C9867R.id.trips_fragment_to_full_screen_dialog_fragment;
        }

        public static /* synthetic */ TripsFragmentToFullScreenDialogFragment copy$default(TripsFragmentToFullScreenDialogFragment tripsFragmentToFullScreenDialogFragment, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsFragmentToFullScreenDialogFragment.json;
            }
            return tripsFragmentToFullScreenDialogFragment.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getJson() {
            return this.json;
        }

        @NotNull
        public final TripsFragmentToFullScreenDialogFragment copy(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            return new TripsFragmentToFullScreenDialogFragment(json);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsFragmentToFullScreenDialogFragment) && Intrinsics.m123810e(this.json, ((TripsFragmentToFullScreenDialogFragment) other).json);
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString(TypeaheadConstants.RESPONSE_FORMAT, this.json);
            return bundle;
        }

        @NotNull
        public final String getJson() {
            return this.json;
        }

        public int hashCode() {
            return this.json.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsFragmentToFullScreenDialogFragment(json=" + this.json + ")";
        }
    }

    private TripsTemplateViewFragmentDirections() {
    }

    /* compiled from: TripsTemplateViewFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u0010R\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToTripsMaps;", "Li7/w;", "", C20311h.a.f69492b, C20311h.a.f69493c, "", "zoom", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(FFILjava/lang/String;Ljava/lang/String;)V", "component1", "()F", "component2", "component3", "()I", "component4", "()Ljava/lang/String;", "component5", "copy", "(FFILjava/lang/String;Ljava/lang/String;)Lcom/expedia/trips/template/TripsTemplateViewFragmentDirections$TripsFragmentToTripsMaps;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getLatitude", "getLongitude", "I", "getZoom", "Ljava/lang/String;", "getTitle", "getSubtitle", "actionId", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TripsFragmentToTripsMaps implements InterfaceC33754w {
        private final int actionId;
        private final float latitude;
        private final float longitude;
        private final String subtitle;
        private final String title;
        private final int zoom;

        public TripsFragmentToTripsMaps(float f14, float f15, int i14, String str, String str2) {
            this.latitude = f14;
            this.longitude = f15;
            this.zoom = i14;
            this.title = str;
            this.subtitle = str2;
            this.actionId = C9867R.id.trips_fragment_to_trips_maps;
        }

        public static /* synthetic */ TripsFragmentToTripsMaps copy$default(TripsFragmentToTripsMaps tripsFragmentToTripsMaps, float f14, float f15, int i14, String str, String str2, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                f14 = tripsFragmentToTripsMaps.latitude;
            }
            if ((i15 & 2) != 0) {
                f15 = tripsFragmentToTripsMaps.longitude;
            }
            if ((i15 & 4) != 0) {
                i14 = tripsFragmentToTripsMaps.zoom;
            }
            if ((i15 & 8) != 0) {
                str = tripsFragmentToTripsMaps.title;
            }
            if ((i15 & 16) != 0) {
                str2 = tripsFragmentToTripsMaps.subtitle;
            }
            String str3 = str2;
            int i16 = i14;
            return tripsFragmentToTripsMaps.copy(f14, f15, i16, str, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final float getLatitude() {
            return this.latitude;
        }

        /* renamed from: component2, reason: from getter */
        public final float getLongitude() {
            return this.longitude;
        }

        /* renamed from: component3, reason: from getter */
        public final int getZoom() {
            return this.zoom;
        }

        /* renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component5, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final TripsFragmentToTripsMaps copy(float latitude, float longitude, int zoom, String title, String subtitle) {
            return new TripsFragmentToTripsMaps(latitude, longitude, zoom, title, subtitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsFragmentToTripsMaps)) {
                return false;
            }
            TripsFragmentToTripsMaps tripsFragmentToTripsMaps = (TripsFragmentToTripsMaps) other;
            return Float.compare(this.latitude, tripsFragmentToTripsMaps.latitude) == 0 && Float.compare(this.longitude, tripsFragmentToTripsMaps.longitude) == 0 && this.zoom == tripsFragmentToTripsMaps.zoom && Intrinsics.m123810e(this.title, tripsFragmentToTripsMaps.title) && Intrinsics.m123810e(this.subtitle, tripsFragmentToTripsMaps.subtitle);
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putFloat(C20311h.a.f69492b, this.latitude);
            bundle.putFloat(C20311h.a.f69493c, this.longitude);
            bundle.putInt("zoom", this.zoom);
            bundle.putString("title", this.title);
            bundle.putString(NotificationMessage.NOTIF_KEY_SUB_TITLE, this.subtitle);
            return bundle;
        }

        public final float getLatitude() {
            return this.latitude;
        }

        public final float getLongitude() {
            return this.longitude;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getZoom() {
            return this.zoom;
        }

        public int hashCode() {
            int iHashCode = ((((Float.hashCode(this.latitude) * 31) + Float.hashCode(this.longitude)) * 31) + Integer.hashCode(this.zoom)) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subtitle;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsFragmentToTripsMaps(latitude=" + this.latitude + ", longitude=" + this.longitude + ", zoom=" + this.zoom + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
        }

        public /* synthetic */ TripsFragmentToTripsMaps(float f14, float f15, int i14, String str, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(f14, f15, i14, (i15 & 8) != 0 ? null : str, (i15 & 16) != 0 ? null : str2);
        }
    }
}
