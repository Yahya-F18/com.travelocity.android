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
import java.util.List;
import kotlin.Metadata;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileDataSource.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00030\u0002H&¢\u0006\u0004\b\u0014\u0010\u0006J'\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00030\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00030\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u001a\u0010\u0018J\u001b\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00030\u0002H&¢\u0006\u0004\b\u001c\u0010\u0006¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/services/profile/ProfileDataSource;", "", "Law3/i;", "Lma/e;", "Lcom/expedia/bookings/apollographql/GetTSAFormQuery$Data;", GetTSAFormQuery.OPERATION_NAME, "()Law3/i;", "", "actionContext", "", "Lcom/expedia/bookings/apollographql/type/GraphQLPairInput;", "inputs", "Lcom/expedia/bookings/apollographql/UserSettingFormSubmitMutation$Data;", "performFormSubmitAndGetData", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "Lcom/expedia/bookings/apollographql/AccountFormSubmitMutation$Data;", "performAccountFormSubmitAndGetData", "Lcom/expedia/bookings/apollographql/GetPersonalInfoFormQuery$Data;", GetPersonalInfoFormQuery.OPERATION_NAME, "Lcom/expedia/bookings/apollographql/GetFlightPreferencesFormQuery$Data;", GetFlightPreferencesFormQuery.OPERATION_NAME, "formContext", "Lcom/expedia/bookings/apollographql/Profile/GetRewardProgramsFormQuery$Data;", "getFMMForm", "(Ljava/lang/String;)Law3/i;", "Lcom/expedia/bookings/apollographql/Profile/GetPassportsInitialFormQuery$Data;", "getPassportForm", "Lcom/expedia/bookings/apollographql/GetDeleteAccountFormQuery$Data;", GetDeleteAccountFormQuery.OPERATION_NAME, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ProfileDataSource {

    /* compiled from: ProfileDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC5604i getFMMForm$default(ProfileDataSource profileDataSource, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFMMForm");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            return profileDataSource.getFMMForm(str);
        }

        public static /* synthetic */ InterfaceC5604i getPassportForm$default(ProfileDataSource profileDataSource, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPassportForm");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            return profileDataSource.getPassportForm(str);
        }
    }

    @NotNull
    InterfaceC5604i<C46469e<GetDeleteAccountFormQuery.Data>> getDeleteAccountForm();

    @NotNull
    InterfaceC5604i<C46469e<GetRewardProgramsFormQuery.Data>> getFMMForm(String formContext);

    @NotNull
    InterfaceC5604i<C46469e<GetFlightPreferencesFormQuery.Data>> getFlightPreferencesForm();

    @NotNull
    InterfaceC5604i<C46469e<GetPassportsInitialFormQuery.Data>> getPassportForm(String formContext);

    @NotNull
    InterfaceC5604i<C46469e<GetPersonalInfoFormQuery.Data>> getPersonalInfoForm();

    @NotNull
    InterfaceC5604i<C46469e<GetTSAFormQuery.Data>> getTSAForm();

    @NotNull
    InterfaceC5604i<C46469e<AccountFormSubmitMutation.Data>> performAccountFormSubmitAndGetData(@NotNull String actionContext, @NotNull List<GraphQLPairInput> inputs);

    @NotNull
    InterfaceC5604i<C46469e<UserSettingFormSubmitMutation.Data>> performFormSubmitAndGetData(@NotNull String actionContext, @NotNull List<GraphQLPairInput> inputs);
}
