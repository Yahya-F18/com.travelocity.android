package com.expedia.bookings.services.profile;

import aw3.InterfaceC5604i;
import com.expedia.bookings.apollographql.AccountFormSubmitMutation;
import com.expedia.bookings.apollographql.GetDeleteAccountFormQuery;
import com.expedia.bookings.apollographql.GetFlightPreferencesFormQuery;
import com.expedia.bookings.apollographql.GetPersonalInfoFormQuery;
import com.expedia.bookings.apollographql.GetTSAFormQuery;
import com.expedia.bookings.apollographql.Profile.GetPassportsInitialFormQuery;
import com.expedia.bookings.apollographql.Profile.GetRewardProgramsFormQuery;
import com.expedia.bookings.apollographql.UserSettingFormSubmitMutation;
import com.expedia.bookings.apollographql.type.GraphQLPairInput;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u00013B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\r\u0010\u0010J3\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u000b*\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000f0\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u000f0\u000eH\u0016¢\u0006\u0004\b!\u0010\u0018J\u001b\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u000f0\u000eH\u0016¢\u0006\u0004\b#\u0010\u0018J%\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u000f0\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u000f0\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b)\u0010'J\u001b\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u000f0\u000eH\u0016¢\u0006\u0004\b+\u0010\u0018J1\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u000f0\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b-\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/services/profile/ProfileDataSourceImpl;", "Lcom/expedia/bookings/services/profile/ProfileDataSource;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProvider", "", "pageHeaderValue", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/IContextInputProvider;Ljava/lang/String;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Law3/i;", "Lma/e;", "(Lma/y0;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;)Law3/i;", "Lcom/expedia/bookings/apollographql/GetTSAFormQuery$Data;", GetTSAFormQuery.OPERATION_NAME, "()Law3/i;", "actionContext", "", "Lcom/expedia/bookings/apollographql/type/GraphQLPairInput;", "inputs", "Lcom/expedia/bookings/apollographql/UserSettingFormSubmitMutation$Data;", "performFormSubmitAndGetData", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Data;", GetPersonalInfoFormQuery.OPERATION_NAME, "Lcom/expedia/bookings/apollographql/GetFlightPreferencesFormQuery$Data;", GetFlightPreferencesFormQuery.OPERATION_NAME, "formContext", "Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Data;", "getFMMForm", "(Ljava/lang/String;)Law3/i;", "Lcom/expedia/bookings/apollographql/Profile/GetPassportsInitialFormQuery$Data;", "getPassportForm", "Lcom/expedia/bookings/apollographql/GetDeleteAccountFormQuery$Data;", GetDeleteAccountFormQuery.OPERATION_NAME, "Lcom/expedia/bookings/apollographql/AccountFormSubmitMutation$Data;", "performAccountFormSubmitAndGetData", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "Lna/f;", "headers", "Ljava/util/List;", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ProfileDataSourceImpl implements ProfileDataSource {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String PAGE_SITE_HEADER_NAME = "x-page-id";

    @NotNull
    private final GraphqlClient apolloClient;

    @NotNull
    private final IContextInputProvider contextInputProvider;

    @NotNull
    private final List<HttpHeader> headers;

    /* compiled from: ProfileDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/services/profile/ProfileDataSourceImpl$Companion;", "", "<init>", "()V", "PAGE_SITE_HEADER_NAME", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ProfileDataSourceImpl(@NotNull GraphqlClient apolloClient, @NotNull IContextInputProvider contextInputProvider, @NotNull String pageHeaderValue) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
        this.headers = C41062e.m123518e(new HttpHeader("x-page-id", pageHeaderValue));
    }

    private final <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(InterfaceC46494q0<D> mutation) {
        return GraphqlClient.DefaultImpls.mutate$default(this.apolloClient, mutation, this.headers, null, 4, null);
    }

    private final <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(InterfaceC46510y0<D> query) {
        return GraphqlClient.DefaultImpls.query$default(this.apolloClient, query, this.headers, null, 4, null);
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetDeleteAccountFormQuery.Data>> getDeleteAccountForm() {
        return query(new GetDeleteAccountFormQuery(this.contextInputProvider.getContextInput()));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetRewardProgramsFormQuery.Data>> getFMMForm(String formContext) {
        return query(new GetRewardProgramsFormQuery(this.contextInputProvider.getContextInput(), new AbstractC46506w0.Present(formContext)));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetFlightPreferencesFormQuery.Data>> getFlightPreferencesForm() {
        return query(new GetFlightPreferencesFormQuery(this.contextInputProvider.getContextInput()));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetPassportsInitialFormQuery.Data>> getPassportForm(String formContext) {
        return query(new GetPassportsInitialFormQuery(this.contextInputProvider.getContextInput(), new AbstractC46506w0.Present(formContext)));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetPersonalInfoFormQuery.Data>> getPersonalInfoForm() {
        return query(new GetPersonalInfoFormQuery(this.contextInputProvider.getContextInput()));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<GetTSAFormQuery.Data>> getTSAForm() {
        return query(new GetTSAFormQuery(this.contextInputProvider.getContextInput()));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<AccountFormSubmitMutation.Data>> performAccountFormSubmitAndGetData(@NotNull String actionContext, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new AccountFormSubmitMutation(this.contextInputProvider.getContextInput(), actionContext, inputs));
    }

    @Override // com.expedia.bookings.services.profile.ProfileDataSource
    @NotNull
    public InterfaceC5604i<C46469e<UserSettingFormSubmitMutation.Data>> performFormSubmitAndGetData(@NotNull String actionContext, @NotNull List<GraphQLPairInput> inputs) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return mutate(new UserSettingFormSubmitMutation(this.contextInputProvider.getContextInput(), actionContext, inputs));
    }
}
