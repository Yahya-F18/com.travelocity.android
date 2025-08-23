package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AccountFormSubmitActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitActionImpl_ResponseAdapter;", "", "<init>", "()V", "AccountFormSubmitAction", "Analytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AccountFormSubmitActionImpl_ResponseAdapter {

    @NotNull
    public static final AccountFormSubmitActionImpl_ResponseAdapter INSTANCE = new AccountFormSubmitActionImpl_ResponseAdapter();

    /* compiled from: AccountFormSubmitActionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitActionImpl_ResponseAdapter$AccountFormSubmitAction;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AccountFormSubmitAction implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction> {

        @NotNull
        public static final AccountFormSubmitAction INSTANCE = new AccountFormSubmitAction();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionContext", "inputIds");

        private AccountFormSubmitAction() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            AccountFormSubmitAction.Analytics analytics = null;
            String strFromJson = null;
            String strFromJson2 = null;
            List listFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    analytics = (AccountFormSubmitAction.Analytics) C46463b.m146340d(Analytics.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 3) {
                        break;
                    }
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                }
            }
            if (analytics == null) {
                C46471f.m146418a(reader, "analytics");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "actionContext");
                throw new KotlinNothingValueException();
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction(analytics, strFromJson, strFromJson2, listFromJson);
            }
            C46471f.m146418a(reader, "inputIds");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("analytics");
            C46463b.m146340d(Analytics.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getAnalytics());
            writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
            C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
            writer.mo193593r0("actionContext");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getActionContext());
            writer.mo193593r0("inputIds");
            C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.getInputIds());
        }
    }

    /* compiled from: AccountFormSubmitActionImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitActionImpl_ResponseAdapter$Analytics;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction$Analytics;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction$Analytics;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/AccountFormSubmitAction$Analytics;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Analytics implements InterfaceC46460a<AccountFormSubmitAction.Analytics> {

        @NotNull
        public static final Analytics INSTANCE = new Analytics();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);

        private Analytics() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public AccountFormSubmitAction.Analytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME);
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new AccountFormSubmitAction.Analytics(strFromJson, strFromJson2);
            }
            C46471f.m146418a(reader, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AccountFormSubmitAction.Analytics value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME);
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getLinkName());
            writer.mo193593r0(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID);
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getReferrerId());
        }
    }

    private AccountFormSubmitActionImpl_ResponseAdapter() {
    }
}
