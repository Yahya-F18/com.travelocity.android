package qs1;

import as1.AnalyticsUiState;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import ke.HttpURI;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.BookingConfirmationViewReceiptCard;
import lg1.CommunicationCenterBookingConfirmationNotificationCard;
import lg1.CommunicationCenterImage;
import org.jetbrains.annotations.NotNull;
import vr1.C78266c;

/* compiled from: NotificationModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0018\u0016Be\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b\u001b\u0010'\u0082\u0001\u0002()¨\u0006*"}, m122960d2 = {"Lqs1/x;", "", "", "cardId", "title", "body", "dateText", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/y;", "state", "Lqs1/w;", "menu", "deeplink", "Las1/c;", "impressionAnalytics", "clickAnalytic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/y;Lqs1/w;Ljava/lang/String;Las1/c;Las1/c;)V", "", "l", "()Z", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Lqs1/y;", "i", "()Lqs1/y;", "g", "Lqs1/w;", "h", "()Lqs1/w;", "Las1/c;", "()Las1/c;", "Lqs1/x$a;", "Lqs1/x$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.x */
/* loaded from: classes18.dex */
public abstract class AbstractC63015x {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String cardId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata */
    public final String body;

    /* renamed from: d, reason: from kotlin metadata */
    public final String dateText;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String iconId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC63016y state;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final NotificationMenuModel menu;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String deeplink;

    /* renamed from: i, reason: from kotlin metadata */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    public final AnalyticsUiState clickAnalytic;

    /* compiled from: NotificationModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqs1/x$b;", "Lqs1/x;", "", "cardId", "title", "body", "dateText", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/y;", "state", "Lqs1/w;", "menu", "deeplink", "Las1/c;", "impressionAnalytics", "clickAnalytic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/y;Lqs1/w;Ljava/lang/String;Las1/c;Las1/c;)V", "Llg1/c2;", "card", "(Llg1/c2;)V", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qs1.x$b */
    public static final class b extends AbstractC63015x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String cardId, @NotNull String title, String str, String str2, @NotNull String iconId, @NotNull EnumC63016y state, @NotNull NotificationMenuModel menu, @NotNull String deeplink, AnalyticsUiState c5360c, AnalyticsUiState c5360c2) {
            super(cardId, title, str, str2, iconId, state, menu, deeplink, c5360c, c5360c2, null);
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(iconId, "iconId");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(menu, "menu");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public b(@org.jetbrains.annotations.NotNull lg1.CommunicationCenterNotificationCard r14) {
            /*
                r13 = this;
                java.lang.String r0 = "card"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                java.lang.String r2 = r14.getCardId()
                lg1.c2$i r0 = r14.getTitle()
                ge.c9 r0 = r0.getEgdsStylizedText()
                java.lang.String r3 = r0.getText()
                java.util.List r0 = r14.m137772b()
                r1 = 0
                if (r0 == 0) goto L30
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                lg1.c2$b r0 = (lg1.CommunicationCenterNotificationCard.Body) r0
                if (r0 == 0) goto L30
                ge.c9 r0 = r0.getEgdsStylizedText()
                if (r0 == 0) goto L30
                java.lang.String r0 = r0.getText()
                r4 = r0
                goto L31
            L30:
                r4 = r1
            L31:
                lg1.c2$h r0 = r14.getTimeStamp()
                if (r0 == 0) goto L43
                ge.c9 r0 = r0.getEgdsStylizedText()
                if (r0 == 0) goto L43
                java.lang.String r0 = r0.getText()
                r5 = r0
                goto L44
            L43:
                r5 = r1
            L44:
                lg1.c2$c r0 = r14.getIcon()
                com.bex.graphqlmodels.egds.fragment.Icon r0 = r0.getIcon()
                java.lang.String r6 = r0.getId()
                md0.f30 r0 = r14.getState()
                qs1.y r7 = vr1.C78266c.m245854s(r0)
                qs1.w r8 = new qs1.w
                r8.<init>(r14)
                java.util.List r0 = r14.m137776f()
                if (r0 == 0) goto L94
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                lg1.c2$e r0 = (lg1.CommunicationCenterNotificationCard.Link) r0
                if (r0 == 0) goto L94
                ge.x7 r0 = r0.getEgdsStandardLink()
                if (r0 == 0) goto L94
                ge.x7$a r0 = r0.getLinkAction()
                if (r0 == 0) goto L94
                ke.s3 r0 = r0.getUiLinkAction()
                if (r0 == 0) goto L94
                ke.s3$b r0 = r0.getResource()
                if (r0 == 0) goto L94
                ke.p4 r0 = r0.getUri()
                if (r0 == 0) goto L94
                ke.x1 r0 = r0.getHttpURI()
                if (r0 == 0) goto L94
                java.lang.String r0 = r0.getValue()
                goto L95
            L94:
                r0 = r1
            L95:
                if (r0 != 0) goto L99
                java.lang.String r0 = ""
            L99:
                r9 = r0
                java.util.List r0 = r14.m137775e()
                r10 = 2
                r11 = 0
                if (r0 == 0) goto Lb6
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                lg1.c2$d r0 = (lg1.CommunicationCenterNotificationCard.ImpressionAnalytic) r0
                if (r0 == 0) goto Lb6
                ke.n r0 = r0.getClientSideImpressionEventAnalytics()
                if (r0 == 0) goto Lb6
                as1.c r12 = new as1.c
                r12.<init>(r0, r11, r10, r1)
                goto Lb7
            Lb6:
                r12 = r1
            Lb7:
                java.util.List r14 = r14.m137776f()
                if (r14 == 0) goto Lec
                java.lang.Object r14 = kotlin.collections.CollectionsKt.firstOrNull(r14)
                lg1.c2$e r14 = (lg1.CommunicationCenterNotificationCard.Link) r14
                if (r14 == 0) goto Lec
                ge.x7 r14 = r14.getEgdsStandardLink()
                if (r14 == 0) goto Lec
                ge.x7$a r14 = r14.getLinkAction()
                if (r14 == 0) goto Lec
                ke.s3 r14 = r14.getUiLinkAction()
                if (r14 == 0) goto Lec
                ke.s3$a r14 = r14.getAnalytics()
                if (r14 == 0) goto Lec
                ke.l r14 = r14.getClientSideAnalytics()
                if (r14 == 0) goto Lec
                as1.c r0 = new as1.c
                r0.<init>(r14, r11, r10, r1)
                r11 = r0
                r1 = r13
                r10 = r12
                goto Lef
            Lec:
                r11 = r1
                r10 = r12
                r1 = r13
            Lef:
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: qs1.AbstractC63015x.b.<init>(lg1.c2):void");
        }
    }

    public /* synthetic */ AbstractC63015x(String str, String str2, String str3, String str4, String str5, EnumC63016y enumC63016y, NotificationMenuModel c63014w, String str6, AnalyticsUiState c5360c, AnalyticsUiState c5360c2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, enumC63016y, c63014w, str6, c5360c, c5360c2);
    }

    /* renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* renamed from: c, reason: from getter */
    public final AnalyticsUiState getClickAnalytic() {
        return this.clickAnalytic;
    }

    /* renamed from: d, reason: from getter */
    public final String getDateText() {
        return this.dateText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* renamed from: g, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final NotificationMenuModel getMenu() {
        return this.menu;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EnumC63016y getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: k */
    public final boolean m196150k() {
        return this.state == EnumC63016y.f251422e;
    }

    /* renamed from: l */
    public final boolean m196151l() {
        return this.state != EnumC63016y.f251421d;
    }

    /* compiled from: NotificationModel.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0016R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lqs1/x$a;", "Lqs1/x;", "", "cardId", "title", "body", "dateText", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lqs1/y;", "state", "Lqs1/w;", "menu", "deeplink", "Las1/c;", "impressionAnalytics", "clickAnalytic", "Lqs1/b;", "bookingConfirmation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/y;Lqs1/w;Ljava/lang/String;Las1/c;Las1/c;Lqs1/b;)V", "Llg1/q;", "card", "(Llg1/q;)V", "k", "Lqs1/b;", "m", "()Lqs1/b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.x$a */
    public static final class a extends AbstractC63015x {

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final BookingConfirmationModel bookingConfirmation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String cardId, @NotNull String title, String str, String str2, @NotNull String iconId, @NotNull EnumC63016y state, @NotNull NotificationMenuModel menu, @NotNull String deeplink, AnalyticsUiState c5360c, AnalyticsUiState c5360c2, @NotNull BookingConfirmationModel bookingConfirmation) {
            super(cardId, title, str, str2, iconId, state, menu, deeplink, c5360c, c5360c2, null);
            Intrinsics.checkNotNullParameter(cardId, "cardId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(iconId, "iconId");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(menu, "menu");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(bookingConfirmation, "bookingConfirmation");
            this.bookingConfirmation = bookingConfirmation;
        }

        @NotNull
        /* renamed from: m, reason: from getter */
        public final BookingConfirmationModel getBookingConfirmation() {
            return this.bookingConfirmation;
        }

        public a(@NotNull CommunicationCenterBookingConfirmationNotificationCard card) {
            Image c40140c2M138178a;
            CommunicationCenterBookingConfirmationNotificationCard.ImpressionAnalytic fVar;
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM138081a;
            EgdsStylizedText c29399c9M138087a;
            CommunicationCenterBookingConfirmationNotificationCard.Body bVar;
            EgdsStylizedText c29399c9M138073a;
            Intrinsics.checkNotNullParameter(card, "card");
            String strM138059c = card.getCardId();
            String strM87434d = card.getTitle().getEgdsStylizedText().getText();
            List<CommunicationCenterBookingConfirmationNotificationCard.Body> listM138058b = card.m138058b();
            DefaultConstructorMarker defaultConstructorMarker = null;
            String strM87434d2 = (listM138058b == null || (bVar = (CommunicationCenterBookingConfirmationNotificationCard.Body) CollectionsKt.firstOrNull(listM138058b)) == null || (c29399c9M138073a = bVar.getEgdsStylizedText()) == null) ? null : c29399c9M138073a.getText();
            CommunicationCenterBookingConfirmationNotificationCard.TimeStamp iVarM138067k = card.getTimeStamp();
            String strM87434d3 = (iVarM138067k == null || (c29399c9M138087a = iVarM138067k.getEgdsStylizedText()) == null) ? null : c29399c9M138087a.getText();
            String id4 = card.getIcon().getIcon().getId();
            EnumC63016y enumC63016yM245854s = C78266c.m245854s(card.getState());
            NotificationMenuModel c63014w = new NotificationMenuModel(card);
            HttpURI c40261x1M120854b = card.getDeeplink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
            String strM120971b = c40261x1M120854b != null ? c40261x1M120854b.getValue() : null;
            strM120971b = strM120971b == null ? "" : strM120971b;
            List<CommunicationCenterBookingConfirmationNotificationCard.ImpressionAnalytic> listM138063g = card.m138063g();
            int i14 = 2;
            boolean z14 = false;
            AnalyticsUiState c5360c = (listM138063g == null || (fVar = (CommunicationCenterBookingConfirmationNotificationCard.ImpressionAnalytic) CollectionsKt.firstOrNull(listM138063g)) == null || (clientSideImpressionEventAnalyticsM138081a = fVar.getClientSideImpressionEventAnalytics()) == null) ? null : new AnalyticsUiState(clientSideImpressionEventAnalyticsM138081a, z14, i14, defaultConstructorMarker);
            AnalyticsUiState c5360c2 = new AnalyticsUiState(card.getDeeplink().getEgdsStandardLink().getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics(), z14, i14, defaultConstructorMarker);
            CommunicationCenterImage.Image aVarM138176a = card.getImage().getCommunicationCenterImage().getImage();
            String strM120543g = (aVarM138176a == null || (c40140c2M138178a = aVarM138176a.getImage()) == null) ? null : c40140c2M138178a.m120543g();
            String str = strM120543g == null ? "" : strM120543g;
            String strM120857e = card.getViewReceiptCard().getBookingConfirmationViewReceiptCard().getLink().getCommunicationCenterLink().getAction().getUiLinkAction().getResource().getUri().getValue();
            BookingConfirmationViewReceiptCard c43905mM138093a = card.getViewReceiptCard().getBookingConfirmationViewReceiptCard();
            this(strM138059c, strM87434d, strM87434d2, strM87434d3, id4, enumC63016yM245854s, c63014w, strM120971b, c5360c, c5360c2, new BookingConfirmationModel(str, strM120857e, new BookingConfirmationCardModel(c43905mM138093a.getMessage(), c43905mM138093a.getLink().getCommunicationCenterLink().getText(), c43905mM138093a.getIcon().getIcon().getId(), null, 8, null), new AnalyticsUiState(card.getImage().getCommunicationCenterImage().getImpressionAnalytics().getClientSideImpressionEventAnalytics(), z14, i14, defaultConstructorMarker), new AnalyticsUiState(card.getViewReceiptCard().getBookingConfirmationViewReceiptCard().getLink().getCommunicationCenterLink().getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics(), z14, i14, defaultConstructorMarker)));
        }
    }

    public AbstractC63015x(String str, String str2, String str3, String str4, String str5, EnumC63016y enumC63016y, NotificationMenuModel c63014w, String str6, AnalyticsUiState c5360c, AnalyticsUiState c5360c2) {
        this.cardId = str;
        this.title = str2;
        this.body = str3;
        this.dateText = str4;
        this.iconId = str5;
        this.state = enumC63016y;
        this.menu = c63014w;
        this.deeplink = str6;
        this.impressionAnalytics = c5360c;
        this.clickAnalytic = c5360c2;
    }
}
