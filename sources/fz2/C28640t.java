package fz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import fz2.C28643w;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlFileItemFragment;
import p618te.VirtualAgentControlInboundCardMessageFragment;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlInboundQuickReplyFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.VirtualAgentControlOutboundFileMessageElementFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p618te.VirtualAgentControlOutboundTextMessageElementFragment;
import p760y0.SnapshotStateList;
import re.VirtualAgentControlChatHistoryFragment;
import vx2.C78532p0;
import vx2.InboundMsgData;

/* compiled from: VacChatHistoryUpdater.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0018\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010!\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010!\u001a\u00020\u0010H\u0000¢\u0006\u0004\b$\u0010#J'\u0010%\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+JA\u00102\u001a\u0002012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010-\u001a\u00020,2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100)2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020'H\u0002¢\u0006\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0010088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010<¨\u0006>"}, m122960d2 = {"Lfz2/t;", "", "<init>", "()V", "Ly0/v;", "Lre/pg0$a;", "list", "Lfz2/v;", "outboundMessageData", "", "h", "(Ly0/v;Lfz2/v;)V", "Lvx2/x;", "inboundData", "g", "(Ly0/v;Lvx2/x;)V", "", "messageId", "timestamp", "n", "(Ly0/v;Ljava/lang/String;Ljava/lang/String;)V", "date", "", "bold", "l", "(Ly0/v;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "b", "(Ly0/v;Lre/pg0$a;Ljava/lang/String;)V", "Lfz2/u;", "outboundMessageElementData", "k", "(Ly0/v;Lfz2/u;)V", TextNodeElement.JSON_PROPERTY_TEXT, "j", "(Ly0/v;Ljava/lang/String;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/pg0$a;Ljava/lang/String;Ljava/lang/String;)Lre/pg0$a;", "Lte/b8;", "src", "Lkotlin/Pair;", PhoneLaunchActivity.TAG, "(Lte/b8;)Lkotlin/Pair;", "Lte/d8$a;", "inboundMessageGroupFragMessage", "eyebrowTimeStampPair", "", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/v;Lte/d8$a;Lkotlin/Pair;I)Z", "d", "(Lre/pg0$a;)Ljava/lang/String;", "e", "(Lte/b8;)Ljava/lang/String;", "", "Ljava/util/Set;", "messageIdSet", "Lfz2/x;", "Lfz2/x;", "convertor", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.t */
/* loaded from: classes2.dex */
public final class C28640t {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<String> messageIdSet = new LinkedHashSet();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C28644x convertor = new C28644x();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static /* synthetic */ void m85308m(C28640t c28640t, SnapshotStateList snapshotStateList, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            list = null;
        }
        c28640t.m85320l(snapshotStateList, str, str2, list);
    }

    /* renamed from: a */
    public final boolean m85309a(SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, VirtualAgentControlInboundMessageGroupFragment.Message inboundMessageGroupFragMessage, Pair<String, String> eyebrowTimeStampPair, int position) {
        String strM85313e;
        VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = list.get(position).getVirtualAgentControlInboundMessageGroupFragment();
        if (virtualAgentControlInboundMessageGroupFragment == null || !Intrinsics.m123810e(virtualAgentControlInboundMessageGroupFragment.getEyebrow(), eyebrowTimeStampPair.m122970e())) {
            return false;
        }
        List listT1 = CollectionsKt.m123358t1(virtualAgentControlInboundMessageGroupFragment.m225506b());
        int size = listT1.size();
        ListIterator listIterator = listT1.listIterator(size);
        while (listIterator.hasPrevious() && ((strM85313e = m85313e(((VirtualAgentControlInboundMessageGroupFragment.Message) listIterator.previous()).getVirtualAgentControlInboundMessageFragment())) == null || strM85313e.compareTo(eyebrowTimeStampPair.m122971f()) > 0)) {
            size--;
        }
        listT1.add(size, inboundMessageGroupFragMessage);
        list.set(position, new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlInboundMessageGroup", null, new VirtualAgentControlInboundMessageGroupFragment(eyebrowTimeStampPair.m122970e(), listT1, m85313e(((VirtualAgentControlInboundMessageGroupFragment.Message) CollectionsKt.m123304G0(listT1)).getVirtualAgentControlInboundMessageFragment()), "VirtualAgentControlInboundMessageGroup"), null, null));
        return true;
    }

    /* renamed from: b */
    public final void m85310b(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull VirtualAgentControlChatHistoryFragment.Message element, @NotNull String timestamp) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        C28643w.Companion companion = C28643w.INSTANCE;
        int size = list.size();
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = list.listIterator(size);
        while (listIterator.hasPrevious()) {
            VirtualAgentControlChatHistoryFragment.Message messagePrevious = listIterator.previous();
            String strM85312d = m85312d(messagePrevious);
            if (strM85312d != null ? C28643w.INSTANCE.m85340a(strM85312d, timestamp) : false) {
                size = list.indexOf(messagePrevious);
            }
        }
        list.add(size, element);
    }

    /* renamed from: c */
    public final VirtualAgentControlChatHistoryFragment.Message m85311c(VirtualAgentControlChatHistoryFragment.Message element, String messageId, String timestamp) {
        String name;
        String mediaType;
        String mediaUrl;
        List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a;
        VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList;
        VirtualAgentControlFileItemFragment virtualAgentControlFileItemFragment;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a2;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message2;
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = element.getVirtualAgentControlOutboundMessageElementGroupFragment();
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = (virtualAgentControlOutboundMessageElementGroupFragment == null || (listM226031a2 = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message2 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a2, 0)) == null) ? null : message2.getVirtualAgentControlOutboundTextMessageElementFragment();
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment2 = element.getVirtualAgentControlOutboundMessageElementGroupFragment();
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = (virtualAgentControlOutboundMessageElementGroupFragment2 == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment2.m226031a()) == null || (message = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a, 0)) == null) ? null : message.getVirtualAgentControlOutboundFileMessageElementFragment();
        if (virtualAgentControlOutboundTextMessageElementFragment != null) {
            C28644x c28644x = this.convertor;
            String primary = virtualAgentControlOutboundTextMessageElementFragment.getPrimary();
            String str = primary == null ? "" : primary;
            C78532p0 c78532p0 = C78532p0.f321752a;
            return c28644x.m85343c(new VacOutboundMessageElementTextData(str, messageId, timestamp, c78532p0.m246594s(), c78532p0.m246587l(), null, 32, null));
        }
        VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata = (virtualAgentControlOutboundFileMessageElementFragment == null || (listM225797a = virtualAgentControlOutboundFileMessageElementFragment.m225797a()) == null || (attachmentList = (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList) CollectionsKt.m123361v0(listM225797a)) == null || (virtualAgentControlFileItemFragment = attachmentList.getVirtualAgentControlFileItemFragment()) == null) ? null : virtualAgentControlFileItemFragment.getAttachmentMetadata();
        C28644x c28644x2 = this.convertor;
        String status = virtualAgentControlOutboundFileMessageElementFragment != null ? virtualAgentControlOutboundFileMessageElementFragment.getStatus() : null;
        String str2 = status == null ? "" : status;
        if (attachmentMetadata == null || (name = attachmentMetadata.getName()) == null) {
            name = "";
        }
        String str3 = (attachmentMetadata == null || (mediaUrl = attachmentMetadata.getMediaUrl()) == null) ? "" : mediaUrl;
        String str4 = (attachmentMetadata == null || (mediaType = attachmentMetadata.getMediaType()) == null) ? "" : mediaType;
        C78532p0 c78532p02 = C78532p0.f321752a;
        return c28644x2.m85342b(new VacOutboundMessageElementFileData(name, str3, str4, messageId, timestamp, str2, c78532p02.m246587l(), c78532p02.m246586k(), null, 256, null));
    }

    /* renamed from: d */
    public final String m85312d(VirtualAgentControlChatHistoryFragment.Message element) {
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata2;
        if (element.getVirtualAgentControlInboundMessageGroupFragment() != null) {
            return element.getVirtualAgentControlInboundMessageGroupFragment().getTimeStamp();
        }
        if (element.getVirtualAgentControlOutboundMessageElementGroupFragment() == null) {
            VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = element.getVirtualAgentControlMessageSeparatorFragment();
            if (virtualAgentControlMessageSeparatorFragment != null) {
                return virtualAgentControlMessageSeparatorFragment.getTimestamp();
            }
            return null;
        }
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = ((VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123304G0(element.getVirtualAgentControlOutboundMessageElementGroupFragment().m226031a())).getVirtualAgentControlOutboundFileMessageElementFragment();
        if (virtualAgentControlOutboundFileMessageElementFragment != null && (metadata2 = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) != null) {
            metadata2.getTimeStamp();
        }
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = ((VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123304G0(element.getVirtualAgentControlOutboundMessageElementGroupFragment().m226031a())).getVirtualAgentControlOutboundTextMessageElementFragment();
        if (virtualAgentControlOutboundTextMessageElementFragment == null || (metadata = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) == null) {
            return null;
        }
        return metadata.getTimeStamp();
    }

    /* renamed from: e */
    public final String m85313e(VirtualAgentControlInboundMessageFragment element) {
        VirtualAgentControlInboundQuickReplyFragment.Metadata metadata;
        VirtualAgentControlInboundQuickReplyFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        if (element.getVirtualAgentControlInboundTextMessageFragment() != null) {
            return element.getVirtualAgentControlInboundTextMessageFragment().getMetadata().getOnVirtualAgentControlMessageMetadata().getTimeStamp();
        }
        if (element.getVirtualAgentControlInboundDynamicCardMessageFragment() != null) {
            return element.getVirtualAgentControlInboundDynamicCardMessageFragment().getMetadata().getOnVirtualAgentControlMessageMetadata().getTimeStamp();
        }
        if (element.getVirtualAgentControlInboundCardMessageFragment() != null) {
            return element.getVirtualAgentControlInboundCardMessageFragment().getMetadata().getOnVirtualAgentControlMessageMetadata().getTimeStamp();
        }
        if (element.getVirtualAgentControlInboundFileMessageFragment() != null) {
            return element.getVirtualAgentControlInboundFileMessageFragment().getMetadata().getOnVirtualAgentControlMessageMetadata().getTimeStamp();
        }
        VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment = element.getVirtualAgentControlInboundQuickReplyFragment();
        if (virtualAgentControlInboundQuickReplyFragment == null || (metadata = virtualAgentControlInboundQuickReplyFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null) {
            return null;
        }
        return onVirtualAgentControlMessageMetadata.getTimeStamp();
    }

    /* renamed from: f */
    public final Pair<String, String> m85314f(VirtualAgentControlInboundMessageFragment src) {
        String timeStamp;
        String eyebrow;
        String eyebrow2;
        String eyebrow3;
        String eyebrow4;
        String eyebrow5;
        VirtualAgentControlInboundQuickReplyFragment.Metadata metadata;
        VirtualAgentControlInboundQuickReplyFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
        String timeStamp2;
        VirtualAgentControlInboundFileMessageFragment.Metadata metadata2;
        VirtualAgentControlInboundFileMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata2;
        String timeStamp3;
        VirtualAgentControlInboundCardMessageFragment.Metadata metadata3;
        VirtualAgentControlInboundCardMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata3;
        String timeStamp4;
        VirtualAgentControlInboundDynamicCardMessageFragment.Metadata metadata4;
        VirtualAgentControlInboundDynamicCardMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata4;
        String timeStamp5;
        VirtualAgentControlInboundTextMessageFragment.Metadata metadata5;
        VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata5;
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = src.getVirtualAgentControlInboundTextMessageFragment();
        String str = "";
        if (virtualAgentControlInboundTextMessageFragment == null || (metadata5 = virtualAgentControlInboundTextMessageFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata5 = metadata5.getOnVirtualAgentControlMessageMetadata()) == null || (timeStamp = onVirtualAgentControlMessageMetadata5.getTimeStamp()) == null) {
            timeStamp = "";
        }
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = src.getVirtualAgentControlInboundDynamicCardMessageFragment();
        if (virtualAgentControlInboundDynamicCardMessageFragment != null && (metadata4 = virtualAgentControlInboundDynamicCardMessageFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata4 = metadata4.getOnVirtualAgentControlMessageMetadata()) != null && (timeStamp5 = onVirtualAgentControlMessageMetadata4.getTimeStamp()) != null) {
            timeStamp = timeStamp5;
        }
        VirtualAgentControlInboundCardMessageFragment virtualAgentControlInboundCardMessageFragment = src.getVirtualAgentControlInboundCardMessageFragment();
        if (virtualAgentControlInboundCardMessageFragment != null && (metadata3 = virtualAgentControlInboundCardMessageFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata3 = metadata3.getOnVirtualAgentControlMessageMetadata()) != null && (timeStamp4 = onVirtualAgentControlMessageMetadata3.getTimeStamp()) != null) {
            timeStamp = timeStamp4;
        }
        VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = src.getVirtualAgentControlInboundFileMessageFragment();
        if (virtualAgentControlInboundFileMessageFragment != null && (metadata2 = virtualAgentControlInboundFileMessageFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata2 = metadata2.getOnVirtualAgentControlMessageMetadata()) != null && (timeStamp3 = onVirtualAgentControlMessageMetadata2.getTimeStamp()) != null) {
            timeStamp = timeStamp3;
        }
        VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment = src.getVirtualAgentControlInboundQuickReplyFragment();
        if (virtualAgentControlInboundQuickReplyFragment != null && (metadata = virtualAgentControlInboundQuickReplyFragment.getMetadata()) != null && (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) != null && (timeStamp2 = onVirtualAgentControlMessageMetadata.getTimeStamp()) != null) {
            timeStamp = timeStamp2;
        }
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment2 = src.getVirtualAgentControlInboundTextMessageFragment();
        if (virtualAgentControlInboundTextMessageFragment2 != null && (eyebrow5 = virtualAgentControlInboundTextMessageFragment2.getEyebrow()) != null) {
            str = eyebrow5;
        }
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment2 = src.getVirtualAgentControlInboundDynamicCardMessageFragment();
        if (virtualAgentControlInboundDynamicCardMessageFragment2 != null && (eyebrow4 = virtualAgentControlInboundDynamicCardMessageFragment2.getEyebrow()) != null) {
            str = eyebrow4;
        }
        VirtualAgentControlInboundCardMessageFragment virtualAgentControlInboundCardMessageFragment2 = src.getVirtualAgentControlInboundCardMessageFragment();
        if (virtualAgentControlInboundCardMessageFragment2 != null && (eyebrow3 = virtualAgentControlInboundCardMessageFragment2.getEyebrow()) != null) {
            str = eyebrow3;
        }
        VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment2 = src.getVirtualAgentControlInboundFileMessageFragment();
        if (virtualAgentControlInboundFileMessageFragment2 != null && (eyebrow2 = virtualAgentControlInboundFileMessageFragment2.getEyebrow()) != null) {
            str = eyebrow2;
        }
        VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment2 = src.getVirtualAgentControlInboundQuickReplyFragment();
        if (virtualAgentControlInboundQuickReplyFragment2 != null && (eyebrow = virtualAgentControlInboundQuickReplyFragment2.getEyebrow()) != null) {
            str = eyebrow;
        }
        return new Pair<>(str, timeStamp);
    }

    /* renamed from: g */
    public final void m85315g(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull InboundMsgData inboundData) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(inboundData, "inboundData");
        VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = inboundData.getInboundMsg().getVirtualAgentControlInboundMessageGroupFragment();
        if (virtualAgentControlInboundMessageGroupFragment != null) {
            for (VirtualAgentControlInboundMessageGroupFragment.Message message : virtualAgentControlInboundMessageGroupFragment.m225506b()) {
                Pair<String, String> pairM85314f = m85314f(message.getVirtualAgentControlInboundMessageFragment());
                VirtualAgentControlInboundMessageGroupFragment.Message message2 = new VirtualAgentControlInboundMessageGroupFragment.Message("VirtualAgentControlInboundMessage", message.getVirtualAgentControlInboundMessageFragment());
                C28643w.Companion companion = C28643w.INSTANCE;
                int size = list.size();
                ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = list.listIterator(size);
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    VirtualAgentControlChatHistoryFragment.Message messagePrevious = listIterator.previous();
                    String strM85312d = m85312d(messagePrevious);
                    if (strM85312d != null ? C28643w.INSTANCE.m85340a(strM85312d, pairM85314f.m122971f()) : false) {
                        size = list.indexOf(messagePrevious);
                    }
                }
                int i14 = size - 1;
                boolean zM85309a = i14 >= 0 ? m85309a(list, message2, pairM85314f, i14) : false;
                if (!zM85309a && size < list.size()) {
                    zM85309a = m85309a(list, message2, pairM85314f, size);
                }
                if (!zM85309a) {
                    list.add(size, new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlInboundMessageGroup", null, new VirtualAgentControlInboundMessageGroupFragment(pairM85314f.m122970e(), C41062e.m123518e(message2), pairM85314f.m122971f(), "VirtualAgentControlInboundMessageGroup"), null, null));
                }
            }
        }
    }

    /* renamed from: h */
    public final void m85316h(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull VacOutboundMessageElementTextData outboundMessageData) {
        int iNextIndex;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(outboundMessageData, "outboundMessageData");
        C28644x c28644x = new C28644x();
        if (this.messageIdSet.contains(outboundMessageData.getMessageId())) {
            ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = listIterator.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
                if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a, 0)) == null || (virtualAgentControlOutboundTextMessageElementFragment = message.getVirtualAgentControlOutboundTextMessageElementFragment()) == null || (metadata = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) == null) ? null : metadata.getMessageId(), outboundMessageData.getMessageId())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            list.remove(iNextIndex);
        }
        VirtualAgentControlChatHistoryFragment.Message messageM85343c = c28644x.m85343c(outboundMessageData);
        this.messageIdSet.add(outboundMessageData.getMessageId());
        list.add(messageM85343c);
    }

    /* renamed from: i */
    public final void m85317i(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull String text) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(text, "text");
        VirtualAgentControlChatHistoryFragment.Message messageM85354n = this.convertor.m85354n(text);
        if (messageM85354n != null) {
            list.add(messageM85354n);
        }
    }

    /* renamed from: j */
    public final void m85318j(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull String text) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(text, "text");
        VirtualAgentControlChatHistoryFragment.Message messageM85355o = this.convertor.m85355o(text);
        if (messageM85355o != null) {
            list.add(messageM85355o);
        }
    }

    /* renamed from: k */
    public final void m85319k(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull VacOutboundMessageElementFileData outboundMessageElementData) {
        int iNextIndex;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(outboundMessageElementData, "outboundMessageElementData");
        C28644x c28644x = new C28644x();
        if (this.messageIdSet.contains(outboundMessageElementData.getMessageId())) {
            ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = listIterator.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
                if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a, 0)) == null || (virtualAgentControlOutboundFileMessageElementFragment = message.getVirtualAgentControlOutboundFileMessageElementFragment()) == null || (metadata = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) == null) ? null : metadata.getMessageId(), outboundMessageElementData.getMessageId())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            list.remove(iNextIndex);
        }
        VirtualAgentControlChatHistoryFragment.Message messageM85342b = c28644x.m85342b(outboundMessageElementData);
        this.messageIdSet.add(outboundMessageElementData.getMessageId());
        list.add(messageM85342b);
    }

    /* renamed from: l */
    public final void m85320l(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull String date, @NotNull String timestamp, List<String> bold) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        m85310b(list, this.convertor.m85344d(date, timestamp, bold), timestamp);
    }

    /* renamed from: n */
    public final void m85321n(@NotNull SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull String messageId, @NotNull String timestamp) {
        int iIntValue;
        int iNextIndex;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a2;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message2;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = list.listIterator(list.size());
        while (true) {
            iIntValue = -1;
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = listIterator.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment == null || (listM226031a2 = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message2 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a2, 0)) == null || (virtualAgentControlOutboundTextMessageElementFragment = message2.getVirtualAgentControlOutboundTextMessageElementFragment()) == null || (metadata2 = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) == null) ? null : metadata2.getMessageId(), messageId)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator2 = list.listIterator(list.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment2 = listIterator2.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment2 == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment2.m226031a()) == null || (message = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a, 0)) == null || (virtualAgentControlOutboundFileMessageElementFragment = message.getVirtualAgentControlOutboundFileMessageElementFragment()) == null || (metadata = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) == null) ? null : metadata.getMessageId(), messageId)) {
                iIntValue = listIterator2.nextIndex();
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(iNextIndex);
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        if (num != null) {
            iIntValue = num.intValue();
        }
        if (iIntValue >= 0) {
            VirtualAgentControlChatHistoryFragment.Message message3 = list.get(iIntValue);
            VirtualAgentControlChatHistoryFragment.Message messageM85311c = m85311c(message3, messageId, timestamp);
            list.remove(message3);
            C28643w.Companion companion = C28643w.INSTANCE;
            int size = list.size();
            ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator3 = list.listIterator(size);
            while (listIterator3.hasPrevious()) {
                VirtualAgentControlChatHistoryFragment.Message messagePrevious = listIterator3.previous();
                String strM85312d = m85312d(messagePrevious);
                if (strM85312d != null ? C28643w.INSTANCE.m85340a(strM85312d, timestamp) : false) {
                    size = list.indexOf(messagePrevious);
                }
            }
            list.add(size, messageM85311c);
        }
    }
}
