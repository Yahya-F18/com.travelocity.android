package aw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw1.ChannelData;
import hm.EditContactInformationPhoneNumberMutation;
import hm.UpdateChannelsInfoMutation;
import java.util.ArrayList;
import java.util.List;
import jm.CommunicationPreferencesChannelSelectionForm;
import jm.UniversalProfileCategoryChannelsResponse;
import jm.UniversalProfileChannelSaveButton;
import jm.UniversalProfileCommunicationPreferencesCheckBoxComponent;
import jm.UniversalProfileCommunicationPreferencesSMSContactInfoForm;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCommunicationPreferenceRequestInput;
import md0.UniversalProfileCommunicationPreferenceUpdateInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfilePhoneInput;
import md0.UniversalProfileSmsContactInformationRequestInput;
import md0.ds4;
import md0.ey4;
import md0.m30;
import md0.ot4;
import md0.pw4;
import md0.qv4;
import md0.wt4;
import md0.zt4;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAccountTakeOverWidget;
import tm.UniversalProfileContactInformationSaveAction;

/* compiled from: CommPrefMutationBuilder.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001e2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Law1/b;", "", "<init>", "()V", "Lmd0/u40;", "context", "Lmd0/ey4;", "subExperienceType", "Lmd0/wt4;", "universalProfileCommunicationPreferencesCategoryType", "", "Lmd0/cs4;", "listTakeOverWidget", "", "countryCode", "phoneNumber", "Lma/q0;", "Lhm/b$b;", "b", "(Lmd0/u40;Lmd0/ey4;Lmd0/wt4;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lma/q0;", "Lcw1/a;", "channelDataList", "Lhm/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/ey4;Ljava/util/List;Ljava/util/List;)Lma/q0;", "Ljm/t0;", "universalProfileCategoryChannelsResponse", "e", "(Ljm/t0;)Ljava/lang/String;", "token", "", "d", "(Ljava/lang/String;)Ljava/util/List;", "Lmd0/ut4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw1.b */
/* loaded from: classes18.dex */
public final class C5474b {

    /* renamed from: a */
    @NotNull
    public static final C5474b f29427a = new C5474b();

    @NotNull
    /* renamed from: a */
    public final InterfaceC46494q0<UpdateChannelsInfoMutation.Data> m25233a(@NotNull ContextInput context, @NotNull ey4 subExperienceType, List<ChannelData> channelDataList, @NotNull List<UniversalProfileAccountTakeOverWidgetRequestInput> listTakeOverWidget) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subExperienceType, "subExperienceType");
        Intrinsics.checkNotNullParameter(listTakeOverWidget, "listTakeOverWidget");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(pw4.f198012p);
        return new UpdateChannelsInfoMutation(context, new UniversalProfileContextInput(companion.m146518b(listTakeOverWidget), null, null, null, companion.m146518b(zt4.f207875g), null, null, companion.m146518b(qv4.f198659h), abstractC46506w0M146519c, null, null, null, companion.m146518b(subExperienceType), 3694, null), new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null), new UniversalProfileCommunicationPreferenceRequestInput(m25235c(channelDataList == null ? C41063f.m123527n() : channelDataList)));
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC46494q0<EditContactInformationPhoneNumberMutation.Data> m25234b(@NotNull ContextInput context, @NotNull ey4 subExperienceType, wt4 universalProfileCommunicationPreferencesCategoryType, @NotNull List<UniversalProfileAccountTakeOverWidgetRequestInput> listTakeOverWidget, @NotNull String countryCode, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(subExperienceType, "subExperienceType");
        Intrinsics.checkNotNullParameter(listTakeOverWidget, "listTakeOverWidget");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(pw4.f198014r);
        AbstractC46506w0.Present presentM146518b = companion.m146518b(qv4.f198659h);
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(subExperienceType);
        return new EditContactInformationPhoneNumberMutation(context, new UniversalProfileContextInput(companion.m146518b(listTakeOverWidget), null, null, companion.m146518b(universalProfileCommunicationPreferencesCategoryType), companion.m146518b(zt4.f207875g), null, null, presentM146518b, abstractC46506w0M146519c, null, null, null, presentM146518b2, 3686, null), new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null), new UniversalProfileSmsContactInformationRequestInput(new UniversalProfilePhoneInput(companion.m146518b(countryCode), companion.m146518b(phoneNumber), companion.m146518b(Boolean.TRUE))));
    }

    /* renamed from: c */
    public final List<UniversalProfileCommunicationPreferenceUpdateInput> m25235c(List<ChannelData> channelDataList) {
        ArrayList arrayList = new ArrayList();
        for (ChannelData channelData : channelDataList) {
            wt4 category = channelData.getCategory();
            if (category == null) {
                category = wt4.f205687t;
            }
            arrayList.add(new UniversalProfileCommunicationPreferenceUpdateInput(category, AbstractC46506w0.INSTANCE.m146519c(channelData.m60814b())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final List<UniversalProfileAccountTakeOverWidgetRequestInput> m25236d(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UniversalProfileAccountTakeOverWidgetRequestInput(AbstractC46506w0.INSTANCE.m146518b(token), ds4.f190022h));
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public final String m25237e(@NotNull UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse) {
        CommunicationPreferencesChannelSelectionForm communicationPreferencesChannelSelectionForm;
        List<CommunicationPreferencesChannelSelectionForm.ChannelOption> listM111171a;
        UniversalProfileCommunicationPreferencesCheckBoxComponent universalProfileCommunicationPreferencesCheckBoxComponent;
        UniversalProfileCommunicationPreferencesCheckBoxComponent.CommPrefsSMSContactInfo commPrefsSMSContactInfo;
        UniversalProfileCommunicationPreferencesSMSContactInfoForm universalProfileCommunicationPreferencesSMSContactInfoForm;
        UniversalProfileCommunicationPreferencesSMSContactInfoForm.Save save;
        UniversalProfileChannelSaveButton universalProfileChannelSaveButton;
        UniversalProfileChannelSaveButton.Action action;
        UniversalProfileContactInformationSaveAction universalProfileContactInformationSaveAction;
        List<UniversalProfileContactInformationSaveAction.AccountTakeOverWidget> listM231430a;
        UniversalProfileContactInformationSaveAction.AccountTakeOverWidget accountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget universalProfileAccountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget;
        String content;
        Intrinsics.checkNotNullParameter(universalProfileCategoryChannelsResponse, "universalProfileCategoryChannelsResponse");
        UniversalProfileCategoryChannelsResponse.CategoryChannel categoryChannel = (UniversalProfileCategoryChannelsResponse.CategoryChannel) CollectionsKt.m123365x0(universalProfileCategoryChannelsResponse.m111259a(), 0);
        if (categoryChannel == null || (communicationPreferencesChannelSelectionForm = categoryChannel.getCommunicationPreferencesChannelSelectionForm()) == null || (listM111171a = communicationPreferencesChannelSelectionForm.m111171a()) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM111171a) {
            if (((CommunicationPreferencesChannelSelectionForm.ChannelOption) obj).getUniversalProfileCommunicationPreferencesCheckBoxComponent().getChannelType() == m30.f195468i) {
                arrayList.add(obj);
            }
        }
        CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption = (CommunicationPreferencesChannelSelectionForm.ChannelOption) CollectionsKt.m123365x0(arrayList, 0);
        return (channelOption == null || (universalProfileCommunicationPreferencesCheckBoxComponent = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent()) == null || (commPrefsSMSContactInfo = universalProfileCommunicationPreferencesCheckBoxComponent.getCommPrefsSMSContactInfo()) == null || (universalProfileCommunicationPreferencesSMSContactInfoForm = commPrefsSMSContactInfo.getUniversalProfileCommunicationPreferencesSMSContactInfoForm()) == null || (save = universalProfileCommunicationPreferencesSMSContactInfoForm.getSave()) == null || (universalProfileChannelSaveButton = save.getUniversalProfileChannelSaveButton()) == null || (action = universalProfileChannelSaveButton.getAction()) == null || (universalProfileContactInformationSaveAction = action.getUniversalProfileContactInformationSaveAction()) == null || (listM231430a = universalProfileContactInformationSaveAction.m231430a()) == null || (accountTakeOverWidget = (UniversalProfileContactInformationSaveAction.AccountTakeOverWidget) CollectionsKt.m123365x0(listM231430a, 0)) == null || (universalProfileAccountTakeOverWidget = accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget()) == null || (onUniversalProfileAccountTakeOverCsrfWidget = universalProfileAccountTakeOverWidget.getOnUniversalProfileAccountTakeOverCsrfWidget()) == null || (content = onUniversalProfileAccountTakeOverCsrfWidget.getContent()) == null) ? "" : content;
    }
}
