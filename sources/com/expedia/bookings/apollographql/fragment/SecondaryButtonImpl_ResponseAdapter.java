package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.AccountFormSubmitActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.FormSubmitActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.RewardProgramActionImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.SecondaryButton;
import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SecondaryButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SecondaryButtonImpl_ResponseAdapter;", "", "<init>", "()V", "SecondaryButton", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SecondaryButtonImpl_ResponseAdapter {

    @NotNull
    public static final SecondaryButtonImpl_ResponseAdapter INSTANCE = new SecondaryButtonImpl_ResponseAdapter();

    /* compiled from: SecondaryButtonImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SecondaryButtonImpl_ResponseAdapter$Action;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton$Action;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Action implements InterfaceC46460a<SecondaryButton.Action> {

        @NotNull
        public static final Action INSTANCE = new Action();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Action() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SecondaryButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            FormSubmitAction formSubmitActionFromJson;
            RewardProgramAction rewardProgramActionFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            AccountFormSubmitAction accountFormSubmitActionFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileFormSubmitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                formSubmitActionFromJson = FormSubmitActionImpl_ResponseAdapter.FormSubmitAction.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                formSubmitActionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileRewardProgramFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                rewardProgramActionFromJson = RewardProgramActionImpl_ResponseAdapter.RewardProgramAction.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                rewardProgramActionFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileAccountFormSubmitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                accountFormSubmitActionFromJson = AccountFormSubmitActionImpl_ResponseAdapter.AccountFormSubmitAction.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new SecondaryButton.Action(strFromJson, formSubmitActionFromJson, rewardProgramActionFromJson, accountFormSubmitActionFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SecondaryButton.Action value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getFormSubmitAction() != null) {
                FormSubmitActionImpl_ResponseAdapter.FormSubmitAction.INSTANCE.toJson(writer, customScalarAdapters, value.getFormSubmitAction());
            }
            if (value.getRewardProgramAction() != null) {
                RewardProgramActionImpl_ResponseAdapter.RewardProgramAction.INSTANCE.toJson(writer, customScalarAdapters, value.getRewardProgramAction());
            }
            if (value.getAccountFormSubmitAction() != null) {
                AccountFormSubmitActionImpl_ResponseAdapter.AccountFormSubmitAction.INSTANCE.toJson(writer, customScalarAdapters, value.getAccountFormSubmitAction());
            }
        }
    }

    /* compiled from: SecondaryButtonImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/SecondaryButtonImpl_ResponseAdapter$SecondaryButton;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SecondaryButton implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.SecondaryButton> {

        @NotNull
        public static final SecondaryButton INSTANCE = new SecondaryButton();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "action");

        private SecondaryButton() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.SecondaryButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            String strFromJson2 = null;
            SecondaryButton.Action action = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        return new com.expedia.bookings.apollographql.fragment.SecondaryButton(strFromJson, strFromJson2, action);
                    }
                    action = (SecondaryButton.Action) C46463b.m146338b(C46463b.m146339c(Action.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.SecondaryButton value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("primary");
            C46496r0<String> c46496r0 = C46463b.f186415i;
            c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
            writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
            c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
            writer.mo193593r0("action");
            C46463b.m146338b(C46463b.m146339c(Action.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getAction());
        }
    }

    private SecondaryButtonImpl_ResponseAdapter() {
    }
}
