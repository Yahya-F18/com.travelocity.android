package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import re.ActivityIndicatorLocalizationFragment;
import re.AttachmentLocalizationFragment;
import re.ErrorLocalizationFragment;
import re.LocalizationContentFragment;
import re.MessageLocalizationFragment;
import re.ParticipantLocalizationFragment;

/* compiled from: VacLocalisationContent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\bM\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000fJ\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u000fJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u000fJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000fJ\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u000fJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000fJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000fJ\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000fJ\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u000fJ\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u000fJ\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u000fJ\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u000fJ\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000fJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000fJ\u0015\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t¢\u0006\u0004\b+\u0010\fJ\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u000fJ\u0015\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t¢\u0006\u0004\b.\u0010\fJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u000fJ\u0015\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020\t¢\u0006\u0004\b1\u0010\fJ\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010\u000fR\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u00103R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u00103R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u00103R\u0016\u0010:\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u00103R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u00103R\u0016\u0010<\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u00103R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u00103R\u0016\u0010?\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u00103R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00103R\u0016\u0010A\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00103R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00103R\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00103R\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010E\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00103R\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103R\u0016\u0010G\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00103R\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00103R\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00103R\u0016\u0010J\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00103R\u0016\u0010K\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u00103R\u0016\u0010L\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00103R\u0016\u0010M\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u00103R\u0016\u0010N\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u00103R\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u00103R\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u00103R\u0016\u0010S\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u00103R\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u00103R\u0016\u0010W\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u00103R\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u00103R\u0016\u0010[\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u00103R\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u00103R\u0016\u0010_\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u00103R\u0016\u0010a\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u00103¨\u0006b"}, m122960d2 = {"Lvx2/p0;", "", "<init>", "()V", "Lre/gy;", "data", "", "r", "(Lre/gy;)V", "", "preferredName", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "d", "b", "F", "G", "B", "", "size", "C", "(I)Ljava/lang/String;", "D", "E", "w", "g", "h", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "y", "p", "q", Defaults.ABLY_VERSION_PARAM, "u", "s", "t", "l", "k", "time", "x", "A", "excessCharacters", "m", "n", "participantDisplayName", "z", "j", "Ljava/lang/String;", "_downloadProcessing", "_downloadSuccess", "_downloadError", "_uploadProcessing", "_uploadSuccess", "_uploadError", "_uploadFileSizeError", "_uploadFileCountError", "_uploadOptionsFiles", "_uploadOptionsPhotos", "_uploadChooseAction", "_uploadFileCountErrorDismiss", "_outboundAttachmentAccessibilityLabelTemplate", "technicalProblem", "exitChatLine1", "exitChatLine2", "seemOffline", "checkConnection", "lostConnection", "tryToReconnect", "unsupportedCardError", "removeExcessCharacters", "removeSingleExcessCharacter", "_separatorToday", "_separatorYesterday", "_statusNotDelivered", "_statusSending", "_statusRetry", "_statusDelivered", "_timestampAccessibilityLabelTemplate", "_messagesLoadedNotificationAnnouncement", "_typeSupplier", "H", "_typeHumanAgent", "I", "_typeTraveler", "J", "_typeVirtualAgent", "K", "_eventJoined", "L", "_eventLeft", "M", "_outboundMessageContextAccessibilityLabel", "N", "_typingIndicatorAccessibilityAnnouncementTemplate", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.p0 */
/* loaded from: classes2.dex */
public final class C78532p0 {

    /* renamed from: A, reason: from kotlin metadata */
    public static String _statusNotDelivered;

    /* renamed from: B, reason: from kotlin metadata */
    public static String _statusSending;

    /* renamed from: C, reason: from kotlin metadata */
    public static String _statusRetry;

    /* renamed from: D, reason: from kotlin metadata */
    public static String _statusDelivered;

    /* renamed from: E, reason: from kotlin metadata */
    public static String _timestampAccessibilityLabelTemplate;

    /* renamed from: F, reason: from kotlin metadata */
    public static String _messagesLoadedNotificationAnnouncement;

    /* renamed from: G, reason: from kotlin metadata */
    public static String _typeSupplier;

    /* renamed from: H, reason: from kotlin metadata */
    public static String _typeHumanAgent;

    /* renamed from: I, reason: from kotlin metadata */
    public static String _typeTraveler;

    /* renamed from: J, reason: from kotlin metadata */
    public static String _typeVirtualAgent;

    /* renamed from: K, reason: from kotlin metadata */
    public static String _eventJoined;

    /* renamed from: L, reason: from kotlin metadata */
    public static String _eventLeft;

    /* renamed from: M, reason: from kotlin metadata */
    public static String _outboundMessageContextAccessibilityLabel;

    /* renamed from: N, reason: from kotlin metadata */
    public static String _typingIndicatorAccessibilityAnnouncementTemplate;

    /* renamed from: b, reason: from kotlin metadata */
    public static String _downloadProcessing;

    /* renamed from: c, reason: from kotlin metadata */
    public static String _downloadSuccess;

    /* renamed from: d, reason: from kotlin metadata */
    public static String _downloadError;

    /* renamed from: e, reason: from kotlin metadata */
    public static String _uploadProcessing;

    /* renamed from: f, reason: from kotlin metadata */
    public static String _uploadSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    public static String _uploadError;

    /* renamed from: h, reason: from kotlin metadata */
    public static String _uploadFileSizeError;

    /* renamed from: i, reason: from kotlin metadata */
    public static String _uploadFileCountError;

    /* renamed from: j, reason: from kotlin metadata */
    public static String _uploadOptionsFiles;

    /* renamed from: k, reason: from kotlin metadata */
    public static String _uploadOptionsPhotos;

    /* renamed from: l, reason: from kotlin metadata */
    public static String _uploadChooseAction;

    /* renamed from: m, reason: from kotlin metadata */
    public static String _uploadFileCountErrorDismiss;

    /* renamed from: n, reason: from kotlin metadata */
    public static String _outboundAttachmentAccessibilityLabelTemplate;

    /* renamed from: y, reason: from kotlin metadata */
    public static String _separatorToday;

    /* renamed from: z, reason: from kotlin metadata */
    public static String _separatorYesterday;

    /* renamed from: a */
    @NotNull
    public static final C78532p0 f321752a = new C78532p0();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static String technicalProblem = "";

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static String exitChatLine1 = "";

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static String exitChatLine2 = "";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static String seemOffline = "";

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static String checkConnection = "";

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static String lostConnection = "";

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static String tryToReconnect = "";

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static String unsupportedCardError = "";

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static String removeExcessCharacters = "";

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static String removeSingleExcessCharacter = "";

    /* renamed from: O */
    public static final int f321751O = 8;

    @NotNull
    /* renamed from: A */
    public final String m246569A() {
        try {
            return unsupportedCardError;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: B */
    public final String m246570B() {
        try {
            String str = _uploadError;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_uploadError");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: C */
    public final String m246571C(int size) {
        try {
            String str = _uploadFileSizeError;
            if (str == null) {
                Intrinsics.m123828w("_uploadFileSizeError");
                str = null;
            }
            return new Regex("\\$\\{maxFileSize\\}").replace(str, String.valueOf(size));
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: D */
    public final String m246572D() {
        try {
            String str = _uploadOptionsFiles;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_uploadOptionsFiles");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: E */
    public final String m246573E() {
        try {
            String str = _uploadOptionsPhotos;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_uploadOptionsPhotos");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: F */
    public final String m246574F() {
        try {
            String str = _uploadProcessing;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_uploadProcessing");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: G */
    public final String m246575G() {
        try {
            String str = _uploadSuccess;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_uploadSuccess");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: a */
    public final String m246576a() {
        return checkConnection;
    }

    @NotNull
    /* renamed from: b */
    public final String m246577b() {
        try {
            String str = _downloadError;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_downloadError");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: c */
    public final String m246578c() {
        try {
            String str = _downloadProcessing;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_downloadProcessing");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: d */
    public final String m246579d() {
        try {
            String str = _downloadSuccess;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_downloadSuccess");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: e */
    public final String m246580e(@NotNull String preferredName) {
        Intrinsics.checkNotNullParameter(preferredName, "preferredName");
        try {
            String str = _eventJoined;
            if (str == null) {
                Intrinsics.m123828w("_eventJoined");
                str = null;
            }
            return new Regex("\\$\\{participantDisplayName\\}").replace(str, preferredName);
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: f */
    public final String m246581f(@NotNull String preferredName) {
        Intrinsics.checkNotNullParameter(preferredName, "preferredName");
        try {
            String str = _eventLeft;
            if (str == null) {
                Intrinsics.m123828w("_eventLeft");
                str = null;
            }
            return new Regex("\\$\\{participantDisplayName\\}").replace(str, preferredName);
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: g */
    public final String m246582g() {
        return exitChatLine1;
    }

    @NotNull
    /* renamed from: h */
    public final String m246583h() {
        return exitChatLine2;
    }

    @NotNull
    /* renamed from: i */
    public final String m246584i() {
        return lostConnection;
    }

    @NotNull
    /* renamed from: j */
    public final String m246585j() {
        try {
            String str = _messagesLoadedNotificationAnnouncement;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_messagesLoadedNotificationAnnouncement");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: k */
    public final String m246586k() {
        try {
            String str = _outboundAttachmentAccessibilityLabelTemplate;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_outboundAttachmentAccessibilityLabelTemplate");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: l */
    public final String m246587l() {
        try {
            String str = _outboundMessageContextAccessibilityLabel;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_outboundMessageContextAccessibilityLabel");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: m */
    public final String m246588m(@NotNull String excessCharacters) {
        Intrinsics.checkNotNullParameter(excessCharacters, "excessCharacters");
        try {
            return new Regex("\\$\\{excessCharacters\\}").replace(removeExcessCharacters, excessCharacters);
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: n */
    public final String m246589n() {
        try {
            return removeSingleExcessCharacter;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: o */
    public final String m246590o() {
        return seemOffline;
    }

    @NotNull
    /* renamed from: p */
    public final String m246591p() {
        try {
            String str = _separatorToday;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_separatorToday");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: q */
    public final String m246592q() {
        try {
            String str = _separatorYesterday;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_separatorYesterday");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: r */
    public final void m246593r(@NotNull LocalizationContentFragment data) {
        ActivityIndicatorLocalizationFragment activityIndicatorLocalizationFragmentM200588a;
        ParticipantLocalizationFragment participantLocalizationFragmentM200598a;
        MessageLocalizationFragment messageLocalizationFragmentM200596a;
        ErrorLocalizationFragment errorLocalizationFragmentM200594a;
        AttachmentLocalizationFragment attachmentLocalizationFragmentM200590a;
        Intrinsics.checkNotNullParameter(data, "data");
        LocalizationContentFragment.Attachment bVarM200582b = data.getAttachment();
        if (bVarM200582b != null && (attachmentLocalizationFragmentM200590a = bVarM200582b.getAttachmentLocalizationFragment()) != null) {
            _downloadProcessing = attachmentLocalizationFragmentM200590a.getDownloadProcessing();
            _downloadSuccess = attachmentLocalizationFragmentM200590a.getDownloadSuccess();
            _downloadError = attachmentLocalizationFragmentM200590a.getDownloadError();
            _uploadProcessing = attachmentLocalizationFragmentM200590a.getUploadProcessing();
            _uploadSuccess = attachmentLocalizationFragmentM200590a.getUploadSuccess();
            _uploadError = attachmentLocalizationFragmentM200590a.getUploadError();
            _uploadFileSizeError = attachmentLocalizationFragmentM200590a.getUploadFileSizeError();
            _uploadFileCountError = attachmentLocalizationFragmentM200590a.getUploadFileCountError();
            _uploadOptionsFiles = attachmentLocalizationFragmentM200590a.getUploadOptionsFiles();
            _uploadOptionsPhotos = attachmentLocalizationFragmentM200590a.getUploadOptionsPhotos();
            _uploadFileCountErrorDismiss = attachmentLocalizationFragmentM200590a.getUploadFileCountErrorDismiss();
            _uploadChooseAction = attachmentLocalizationFragmentM200590a.getUploadChooseAction();
            _outboundAttachmentAccessibilityLabelTemplate = attachmentLocalizationFragmentM200590a.getOutboundAttachmentAccessibilityLabelTemplate();
        }
        LocalizationContentFragment.Error dVarM200584d = data.getError();
        if (dVarM200584d != null && (errorLocalizationFragmentM200594a = dVarM200584d.getErrorLocalizationFragment()) != null) {
            technicalProblem = errorLocalizationFragmentM200594a.getTechnicalProblem();
            exitChatLine1 = errorLocalizationFragmentM200594a.getExitChatLine1();
            exitChatLine2 = errorLocalizationFragmentM200594a.getExitChatLine2();
            seemOffline = errorLocalizationFragmentM200594a.getSeemOffline();
            checkConnection = errorLocalizationFragmentM200594a.getCheckConnection();
            lostConnection = errorLocalizationFragmentM200594a.getLostConnection();
            tryToReconnect = errorLocalizationFragmentM200594a.getRefreshToContinue();
            unsupportedCardError = errorLocalizationFragmentM200594a.getUnsupprtedCardError();
            removeExcessCharacters = errorLocalizationFragmentM200594a.getRemoveExcessCharacters();
            removeSingleExcessCharacter = errorLocalizationFragmentM200594a.getRemoveSingleExcessCharacter();
        }
        LocalizationContentFragment.Message eVarM200586f = data.getMessage();
        if (eVarM200586f != null && (messageLocalizationFragmentM200596a = eVarM200586f.getMessageLocalizationFragment()) != null) {
            _separatorToday = messageLocalizationFragmentM200596a.getSeparatorToday();
            _separatorYesterday = messageLocalizationFragmentM200596a.getSeparatorYesterday();
            _statusNotDelivered = messageLocalizationFragmentM200596a.getStatusNotDelivered();
            _statusSending = messageLocalizationFragmentM200596a.getStatusSending();
            _statusRetry = messageLocalizationFragmentM200596a.getStatusRetry();
            _statusDelivered = messageLocalizationFragmentM200596a.getStatusDelivered();
            _timestampAccessibilityLabelTemplate = messageLocalizationFragmentM200596a.getTimestampAccessibilityLabelTemplate();
            _messagesLoadedNotificationAnnouncement = messageLocalizationFragmentM200596a.getMessagesLoadedNotificationAnnouncement();
        }
        LocalizationContentFragment.Participant fVarM200587g = data.getParticipant();
        if (fVarM200587g != null && (participantLocalizationFragmentM200598a = fVarM200587g.getParticipantLocalizationFragment()) != null) {
            _typeSupplier = participantLocalizationFragmentM200598a.getTypeSupplier();
            _typeHumanAgent = participantLocalizationFragmentM200598a.getTypeHumanAgent();
            _typeTraveler = participantLocalizationFragmentM200598a.getTypeTraveler();
            _typeVirtualAgent = participantLocalizationFragmentM200598a.getTypeVirtualAgent();
            _eventJoined = participantLocalizationFragmentM200598a.getEventJoined();
            _eventLeft = participantLocalizationFragmentM200598a.getEventLeft();
            _outboundMessageContextAccessibilityLabel = participantLocalizationFragmentM200598a.getOutboundMessageContextAccessibilityLabel();
        }
        LocalizationContentFragment.ActivityIndicator aVarM200581a = data.getActivityIndicator();
        if (aVarM200581a == null || (activityIndicatorLocalizationFragmentM200588a = aVarM200581a.getActivityIndicatorLocalizationFragment()) == null) {
            return;
        }
        _typingIndicatorAccessibilityAnnouncementTemplate = activityIndicatorLocalizationFragmentM200588a.getTypingIndicatorAccessibilityAnnouncementTemplate();
    }

    @NotNull
    /* renamed from: s */
    public final String m246594s() {
        try {
            String str = _statusDelivered;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_statusDelivered");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: t */
    public final String m246595t() {
        try {
            String str = _statusNotDelivered;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_statusNotDelivered");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: u */
    public final String m246596u() {
        try {
            String str = _statusRetry;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_statusRetry");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: v */
    public final String m246597v() {
        try {
            String str = _statusSending;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("_statusSending");
            return null;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: w */
    public final String m246598w() {
        return technicalProblem;
    }

    @NotNull
    /* renamed from: x */
    public final String m246599x(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        try {
            String str = _timestampAccessibilityLabelTemplate;
            if (str == null) {
                Intrinsics.m123828w("_timestampAccessibilityLabelTemplate");
                str = null;
            }
            return new Regex("\\$\\{timeStamp\\}").replace(str, time);
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    /* renamed from: y */
    public final String m246600y() {
        return tryToReconnect;
    }

    @NotNull
    /* renamed from: z */
    public final String m246601z(@NotNull String participantDisplayName) {
        Intrinsics.checkNotNullParameter(participantDisplayName, "participantDisplayName");
        try {
            String str = _typingIndicatorAccessibilityAnnouncementTemplate;
            if (str == null) {
                Intrinsics.m123828w("_typingIndicatorAccessibilityAnnouncementTemplate");
                str = null;
            }
            return new Regex("\\$\\{participantDisplayName\\}").replace(str, participantDisplayName);
        } catch (Exception unused) {
            return "";
        }
    }
}
