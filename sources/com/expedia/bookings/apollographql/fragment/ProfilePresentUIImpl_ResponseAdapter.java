package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.ProfileActionDialogAPIComponentImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileFormBottomSheetImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponentImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.ProfilePresentUI;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProfilePresentUIImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUIImpl_ResponseAdapter;", "", "<init>", "()V", "ProfilePresentUI", "Content", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfilePresentUIImpl_ResponseAdapter {

    @NotNull
    public static final ProfilePresentUIImpl_ResponseAdapter INSTANCE = new ProfilePresentUIImpl_ResponseAdapter();

    /* compiled from: ProfilePresentUIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUIImpl_ResponseAdapter$Content;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI$Content;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI$Content;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI$Content;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Content implements InterfaceC46460a<ProfilePresentUI.Content> {

        @NotNull
        public static final Content INSTANCE = new Content();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Content() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public ProfilePresentUI.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            ProfileFormVerticalComponent profileFormVerticalComponentFromJson;
            ProfileFormBottomSheet profileFormBottomSheetFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            ProfileActionDialogAPIComponent profileActionDialogAPIComponentFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileAccountFormVerticalComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileFormVerticalComponentFromJson = ProfileFormVerticalComponentImpl_ResponseAdapter.ProfileFormVerticalComponent.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                profileFormVerticalComponentFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileAccountFormBottomSheetComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileFormBottomSheetFromJson = ProfileFormBottomSheetImpl_ResponseAdapter.ProfileFormBottomSheet.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                profileFormBottomSheetFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("ProfileActionDialogComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                profileActionDialogAPIComponentFromJson = ProfileActionDialogAPIComponentImpl_ResponseAdapter.ProfileActionDialogAPIComponent.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new ProfilePresentUI.Content(strFromJson, profileFormVerticalComponentFromJson, profileFormBottomSheetFromJson, profileActionDialogAPIComponentFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfilePresentUI.Content value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getProfileFormVerticalComponent() != null) {
                ProfileFormVerticalComponentImpl_ResponseAdapter.ProfileFormVerticalComponent.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileFormVerticalComponent());
            }
            if (value.getProfileFormBottomSheet() != null) {
                ProfileFormBottomSheetImpl_ResponseAdapter.ProfileFormBottomSheet.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileFormBottomSheet());
            }
            if (value.getProfileActionDialogAPIComponent() != null) {
                ProfileActionDialogAPIComponentImpl_ResponseAdapter.ProfileActionDialogAPIComponent.INSTANCE.toJson(writer, customScalarAdapters, value.getProfileActionDialogAPIComponent());
            }
        }
    }

    /* compiled from: ProfilePresentUIImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUIImpl_ResponseAdapter$ProfilePresentUI;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ProfilePresentUI implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.ProfilePresentUI> {

        @NotNull
        public static final ProfilePresentUI INSTANCE = new ProfilePresentUI();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("content");

        private ProfilePresentUI() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.ProfilePresentUI fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            ProfilePresentUI.Content content = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                content = (ProfilePresentUI.Content) C46463b.m146339c(Content.INSTANCE, true).fromJson(reader, customScalarAdapters);
            }
            if (content != null) {
                return new com.expedia.bookings.apollographql.fragment.ProfilePresentUI(content);
            }
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.ProfilePresentUI value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("content");
            C46463b.m146339c(Content.INSTANCE, true).toJson(writer, customScalarAdapters, value.getContent());
        }
    }

    private ProfilePresentUIImpl_ResponseAdapter() {
    }
}
