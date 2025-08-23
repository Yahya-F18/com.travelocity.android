package ps1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import qr1.C62963h;
import re.CommunicationCenterAttachmentListFragment;
import re.CommunicationCenterAttachmentMetadataFragment;
import re.CommunicationCenterMessageFragment;
import re.UiLinkActionFragment;

/* compiled from: AttachmentListItemModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000  2\u00020\u0001:\u0003\u001a\u001b\u0016B=\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0012\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eB'\b\u0012\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\n\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b \u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010#\u001a\u00020!8eX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\"R\u0011\u0010&\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010%¨\u0006'"}, m122960d2 = {"Lps1/b;", "", "", "id", "fileName", "", "fileSize", "mimeType", "url", "iconToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lre/dh$b;", "attachmentList", "(Lre/dh$b;)V", "Lre/gg;", Key.METADATA, "Lre/ve0;", "uiLinkAction", "Lre/os;", "button", "(Lre/gg;Lre/ve0;Lre/os;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "()Ljava/lang/Long;", "d", PhoneLaunchActivity.TAG, "g", "", "()I", "defaultIconToken", "Lh1/c;", "(Landroidx/compose/runtime/a;I)Lh1/c;", IconElement.JSON_PROPERTY_ICON, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ps1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC60918b {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String fileName;

    /* renamed from: c, reason: from kotlin metadata */
    public final Long fileSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String mimeType;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: f, reason: from kotlin metadata */
    public final String iconToken;

    /* compiled from: AttachmentListItemModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lps1/b$a;", "", "<init>", "()V", "Lre/dh$b;", "attachmentListItem", "Lps1/b;", "b", "(Lre/dh$b;)Lps1/b;", "Lre/gg;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/dh$b;)Lre/gg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps1.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC60918b m190298b(@NotNull CommunicationCenterMessageFragment.AttachmentList attachmentListItem) {
            Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
            CommunicationCenterAttachmentMetadataFragment communicationCenterAttachmentMetadataFragmentM190299c = m190299c(attachmentListItem);
            Boolean isDocument = communicationCenterAttachmentMetadataFragmentM190299c != null ? communicationCenterAttachmentMetadataFragmentM190299c.getIsDocument() : null;
            if (isDocument == null || Intrinsics.m123810e(isDocument, Boolean.TRUE)) {
                return new b(attachmentListItem);
            }
            if (Intrinsics.m123810e(isDocument, Boolean.FALSE)) {
                return new c(attachmentListItem);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* renamed from: c */
        public final CommunicationCenterAttachmentMetadataFragment m190299c(CommunicationCenterMessageFragment.AttachmentList attachmentList) {
            CommunicationCenterAttachmentListFragment.Metadata metadata = attachmentList.getCommunicationCenterAttachmentListFragment().getMetadata();
            if (metadata != null) {
                return metadata.getCommunicationCenterAttachmentMetadataFragment();
            }
            return null;
        }

        public Companion() {
        }
    }

    /* compiled from: AttachmentListItemModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lps1/b$b;", "Lps1/b;", "Lre/dh$b;", "attachmentListItem", "<init>", "(Lre/dh$b;)V", "", "h", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "defaultIconToken", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps1.b$b */
    public static final class b extends AbstractC60918b {

        /* renamed from: h, reason: from kotlin metadata */
        public final int defaultIconToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull CommunicationCenterMessageFragment.AttachmentList attachmentListItem) {
            super(attachmentListItem, null);
            Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
            this.defaultIconToken = C18515R.drawable.icon__attach_file;
        }

        @Override // ps1.AbstractC60918b
        /* renamed from: a, reason: from getter */
        public int getDefaultIconToken() {
            return this.defaultIconToken;
        }
    }

    /* compiled from: AttachmentListItemModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lps1/b$c;", "Lps1/b;", "Lre/dh$b;", "attachmentListItem", "<init>", "(Lre/dh$b;)V", "", "h", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "defaultIconToken", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps1.b$c */
    public static final class c extends AbstractC60918b {

        /* renamed from: h, reason: from kotlin metadata */
        public final int defaultIconToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull CommunicationCenterMessageFragment.AttachmentList attachmentListItem) {
            super(attachmentListItem, null);
            Intrinsics.checkNotNullParameter(attachmentListItem, "attachmentListItem");
            this.defaultIconToken = C18515R.drawable.icon__image;
        }

        @Override // ps1.AbstractC60918b
        /* renamed from: a, reason: from getter */
        public int getDefaultIconToken() {
            return this.defaultIconToken;
        }
    }

    public /* synthetic */ AbstractC60918b(CommunicationCenterMessageFragment.AttachmentList attachmentList, DefaultConstructorMarker defaultConstructorMarker) {
        this(attachmentList);
    }

    /* renamed from: a */
    public abstract int getDefaultIconToken();

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: c, reason: from getter */
    public final Long getFileSize() {
        return this.fileSize;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final AbstractC31158c m190293d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2086153106);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2086153106, i14, -1, "com.eg.shareduicomponents.communicationcenter.model.attachments.AttachmentListItemModel.<get-icon> (AttachmentListItemModel.kt:23)");
        }
        AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C62963h.m195970k(this.iconToken, null, getDefaultIconToken(), interfaceC3048a, 0, 1), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM223049c;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public AbstractC60918b(String str, String str2, Long l14, String str3, String str4, String str5) {
        this.id = str;
        this.fileName = str2;
        this.fileSize = l14;
        this.mimeType = str3;
        this.url = str4;
        this.iconToken = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC60918b(CommunicationCenterMessageFragment.AttachmentList attachmentList) {
        CommunicationCenterAttachmentMetadataFragment communicationCenterAttachmentMetadataFragmentM190299c = INSTANCE.m190299c(attachmentList);
        CommunicationCenterAttachmentListFragment.Action action = attachmentList.getCommunicationCenterAttachmentListFragment().getAction();
        UiLinkActionFragment uiLinkActionFragment = action != null ? action.getUiLinkActionFragment() : null;
        CommunicationCenterAttachmentListFragment.Button button = attachmentList.getCommunicationCenterAttachmentListFragment().getButton();
        this(communicationCenterAttachmentMetadataFragmentM190299c, uiLinkActionFragment, button != null ? button.getEgdsButtonFragment() : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0019 A[PHI: r1
  0x0019: PHI (r1v12 java.lang.String) = (r1v3 java.lang.String), (r1v13 java.lang.String) binds: [B:18:0x0023, B:12:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC60918b(re.CommunicationCenterAttachmentMetadataFragment r11, re.UiLinkActionFragment r12, re.EgdsButtonFragment r13) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L8
            java.lang.String r1 = r11.getUniqueAttachmentId()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.String r2 = ""
            if (r1 != 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r1
        L10:
            if (r11 == 0) goto L1b
            java.lang.String r1 = r11.getName()
            if (r1 != 0) goto L19
            goto L1b
        L19:
            r5 = r1
            goto L26
        L1b:
            if (r13 == 0) goto L22
            java.lang.String r1 = r13.getPrimary()
            goto L23
        L22:
            r1 = r0
        L23:
            if (r1 != 0) goto L19
            r5 = r2
        L26:
            if (r11 == 0) goto L39
            java.lang.Integer r1 = r11.getFileSize()
            if (r1 == 0) goto L39
            int r1 = r1.intValue()
            long r6 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r6 = r1
            goto L3a
        L39:
            r6 = r0
        L3a:
            if (r11 == 0) goto L41
            java.lang.String r1 = r11.getMediaType()
            goto L42
        L41:
            r1 = r0
        L42:
            if (r1 != 0) goto L46
            r7 = r2
            goto L47
        L46:
            r7 = r1
        L47:
            if (r11 == 0) goto L52
            java.lang.String r1 = r11.getMediaUrl()
            if (r1 != 0) goto L50
            goto L52
        L50:
            r8 = r1
            goto L65
        L52:
            if (r12 == 0) goto L5f
            re.ve0$a r12 = r12.getResource()
            if (r12 == 0) goto L5f
            java.lang.String r12 = r12.getValue()
            goto L60
        L5f:
            r12 = r0
        L60:
            if (r12 != 0) goto L64
            r8 = r2
            goto L65
        L64:
            r8 = r12
        L65:
            if (r11 == 0) goto L73
            re.gg$a r11 = r11.getIcon()
            if (r11 == 0) goto L73
            re.kx r11 = r11.getIconFragment()
            if (r11 != 0) goto L81
        L73:
            if (r13 == 0) goto L80
            re.os$a r11 = r13.getIcon()
            if (r11 == 0) goto L80
            re.kx r11 = r11.getIconFragment()
            goto L81
        L80:
            r11 = r0
        L81:
            if (r11 == 0) goto L87
            java.lang.String r0 = r11.getToken()
        L87:
            r3 = r10
            r9 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ps1.AbstractC60918b.<init>(re.gg, re.ve0, re.os):void");
    }
}
