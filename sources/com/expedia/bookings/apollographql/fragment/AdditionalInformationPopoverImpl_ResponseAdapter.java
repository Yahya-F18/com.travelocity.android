package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.AdditionalInformationPopover;
import com.expedia.bookings.apollographql.fragment.AdditionalInformationPopoverListSectionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.AdditionalInformationPopoverTextSectionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ClientSideAnalyticsImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.IconObjectImpl_ResponseAdapter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AdditionalInformationPopoverImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopoverImpl_ResponseAdapter;", "", "<init>", "()V", "AdditionalInformationPopover", "Icon", "Analytics", "EnrichedSecondary", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdditionalInformationPopoverImpl_ResponseAdapter {

    @NotNull
    public static final AdditionalInformationPopoverImpl_ResponseAdapter INSTANCE = new AdditionalInformationPopoverImpl_ResponseAdapter();

    /* compiled from: AdditionalInformationPopoverImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopoverImpl_ResponseAdapter$AdditionalInformationPopover;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AdditionalInformationPopover implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.AdditionalInformationPopover> {

        @NotNull
        public static final AdditionalInformationPopover INSTANCE = new AdditionalInformationPopover();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "closeLabel", IconElement.JSON_PROPERTY_ICON, "analytics", "secondaries", "enrichedSecondaries");

        private AdditionalInformationPopover() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.AdditionalInformationPopover fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            AdditionalInformationPopover.Icon icon = null;
            AdditionalInformationPopover.Analytics analytics = null;
            List listFromJson = null;
            List listFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    icon = (AdditionalInformationPopover.Icon) C46463b.m146338b(C46463b.m146339c(Icon.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    analytics = (AdditionalInformationPopover.Analytics) C46463b.m146338b(C46463b.m146339c(Analytics.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 4) {
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 5) {
                        break;
                    }
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(EnrichedSecondary.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "secondaries");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new com.expedia.bookings.apollographql.fragment.AdditionalInformationPopover(strFromJson, strFromJson2, icon, analytics, listFromJson, listFromJson2);
            }
            C46471f.m146418a(reader, "enrichedSecondaries");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.AdditionalInformationPopover value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("primary");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
            writer.mo193593r0("closeLabel");
            c46496r0.toJson(writer, customScalarAdapters, value.getCloseLabel());
            writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
            C46463b.m146338b(C46463b.m146339c(Icon.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getIcon());
            writer.mo193593r0("analytics");
            C46463b.m146338b(C46463b.m146339c(Analytics.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
            writer.mo193593r0("secondaries");
            C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getSecondaries());
            writer.mo193593r0("enrichedSecondaries");
            C46463b.m146337a(C46463b.m146339c(EnrichedSecondary.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getEnrichedSecondaries());
        }
    }

    /* compiled from: AdditionalInformationPopoverImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopoverImpl_ResponseAdapter$Analytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Analytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Analytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Analytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Analytics implements InterfaceC46460a<AdditionalInformationPopover.Analytics> {

        @NotNull
        public static final Analytics INSTANCE = new Analytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Analytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public AdditionalInformationPopover.Analytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            ClientSideAnalytics clientSideAnalyticsFromJson = ClientSideAnalyticsImpl_ResponseAdapter.ClientSideAnalytics.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new AdditionalInformationPopover.Analytics(strFromJson, clientSideAnalyticsFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AdditionalInformationPopover.Analytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            ClientSideAnalyticsImpl_ResponseAdapter.ClientSideAnalytics.INSTANCE.toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        }
    }

    /* compiled from: AdditionalInformationPopoverImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopoverImpl_ResponseAdapter$EnrichedSecondary;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$EnrichedSecondary;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$EnrichedSecondary;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$EnrichedSecondary;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class EnrichedSecondary implements InterfaceC46460a<AdditionalInformationPopover.EnrichedSecondary> {

        @NotNull
        public static final EnrichedSecondary INSTANCE = new EnrichedSecondary();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private EnrichedSecondary() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public AdditionalInformationPopover.EnrichedSecondary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            AdditionalInformationPopoverTextSection additionalInformationPopoverTextSectionFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            AdditionalInformationPopoverListSection additionalInformationPopoverListSectionFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("AdditionalInformationPopoverTextSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                additionalInformationPopoverTextSectionFromJson = AdditionalInformationPopoverTextSectionImpl_ResponseAdapter.AdditionalInformationPopoverTextSection.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                additionalInformationPopoverTextSectionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("AdditionalInformationPopoverListSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                additionalInformationPopoverListSectionFromJson = AdditionalInformationPopoverListSectionImpl_ResponseAdapter.AdditionalInformationPopoverListSection.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new AdditionalInformationPopover.EnrichedSecondary(strFromJson, additionalInformationPopoverTextSectionFromJson, additionalInformationPopoverListSectionFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AdditionalInformationPopover.EnrichedSecondary value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getAdditionalInformationPopoverTextSection() != null) {
                AdditionalInformationPopoverTextSectionImpl_ResponseAdapter.AdditionalInformationPopoverTextSection.INSTANCE.toJson(writer, customScalarAdapters, value.getAdditionalInformationPopoverTextSection());
            }
            if (value.getAdditionalInformationPopoverListSection() != null) {
                AdditionalInformationPopoverListSectionImpl_ResponseAdapter.AdditionalInformationPopoverListSection.INSTANCE.toJson(writer, customScalarAdapters, value.getAdditionalInformationPopoverListSection());
            }
        }
    }

    /* compiled from: AdditionalInformationPopoverImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopoverImpl_ResponseAdapter$Icon;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Icon;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Icon;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AdditionalInformationPopover$Icon;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Icon implements InterfaceC46460a<AdditionalInformationPopover.Icon> {

        @NotNull
        public static final Icon INSTANCE = new Icon();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Icon() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public AdditionalInformationPopover.Icon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            IconObject iconObjectFromJson = IconObjectImpl_ResponseAdapter.IconObject.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new AdditionalInformationPopover.Icon(strFromJson, iconObjectFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AdditionalInformationPopover.Icon value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            IconObjectImpl_ResponseAdapter.IconObject.INSTANCE.toJson(writer, customScalarAdapters, value.getIconObject());
        }
    }

    private AdditionalInformationPopoverImpl_ResponseAdapter() {
    }
}
