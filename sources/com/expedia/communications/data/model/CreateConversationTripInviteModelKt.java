package com.expedia.communications.data.model;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p703wg.CreateTripInviteMutation;
import s30.TripsCreateInviteResponse;

/* compiled from: CreateConversationTripInviteModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwg/e$c;", "Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "toCreateConversationTripInviteModel", "(Lwg/e$c;)Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreateConversationTripInviteModelKt {
    public static final CreateConversationTripInviteModel toCreateConversationTripInviteModel(@NotNull CreateTripInviteMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        TripsCreateInviteResponse tripsCreateInviteResponse = data.getCreateTripInvite().getTripsCreateInviteResponse();
        TripsCreateInviteResponse.ShareSheetButton shareSheetButton = tripsCreateInviteResponse != null ? tripsCreateInviteResponse.getShareSheetButton() : null;
        if (shareSheetButton == null) {
            return null;
        }
        String value = shareSheetButton.getLink().getHttpURI().getValue();
        String str = (String) CollectionsKt.firstOrNull(shareSheetButton.m210671c());
        String tripName = shareSheetButton.getTripName();
        String str2 = (String) CollectionsKt.m123306I0(shareSheetButton.m210671c());
        TripsCreateInviteResponse.Image image = shareSheetButton.getImage();
        return new CreateConversationTripInviteModel(value, str, tripName, str2, image != null ? image.getUrl() : null);
    }
}
