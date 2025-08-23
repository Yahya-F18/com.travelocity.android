package ur1;

import android.content.Context;
import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import ur1.InterfaceC76255b;

/* compiled from: CommsCenterClickProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u000eJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u000eJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u000eJ\u001d\u0010#\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u000eJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0010J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0010J\u001d\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\u000eJ\u001d\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u000eJ\u0015\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00106¨\u00067"}, m122960d2 = {"Lur1/d;", "", "Lur1/c;", "handler", "<init>", "(Lur1/c;)V", "Landroid/content/Context;", "context", "", "q", "(Landroid/content/Context;)V", "", "deeplink", "n", "(Landroid/content/Context;Ljava/lang/String;)V", "k", "()V", "title", "url", "l", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "i", "r", "Lsz2/a$a;", "source", "o", "(Lsz2/a$a;)V", "messageId", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/net/Uri;", "uri", "b", "(Landroid/content/Context;Landroid/net/Uri;)V", "d", "s", PhoneLaunchActivity.TAG, "e", "", "unseenNotifications", "unreadConversations", "j", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "g", "Lur1/g;", CarsTestingTags.CHECKBOX_COMPONENT, "p", "(Lur1/g;)V", "", "isExternal", "h", "(Landroid/content/Context;Ljava/lang/String;Z)V", "Lur1/c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.d */
/* loaded from: classes18.dex */
public final class C76257d {

    /* renamed from: b */
    public static final int f309377b = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76256c handler;

    public C76257d(@NotNull InterfaceC76256c handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
    }

    /* renamed from: a */
    public final void m238886a(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt.m130339n0(url)) {
            return;
        }
        this.handler.handle(new InterfaceC76255b.i(context, url));
    }

    /* renamed from: b */
    public final void m238887b(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.m130339n0(string)) {
            return;
        }
        this.handler.handle(new InterfaceC76255b.j(context, uri));
    }

    /* renamed from: c */
    public final void m238888c(@NotNull Context context, @NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.handler.handle(new InterfaceC76255b.a(context, deeplink));
    }

    /* renamed from: d */
    public final void m238889d(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.handler.handle(new InterfaceC76255b.k(context, url));
    }

    /* renamed from: e */
    public final void m238890e() {
        this.handler.handle(InterfaceC76255b.g.f309352a);
    }

    /* renamed from: f */
    public final void m238891f() {
        this.handler.handle(InterfaceC76255b.h.f309353a);
    }

    /* renamed from: g */
    public final void m238892g(@NotNull Context context, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.handler.handle(new InterfaceC76255b.c(context, conversationId));
    }

    /* renamed from: h */
    public final void m238893h(@NotNull Context context, @NotNull String url, boolean isExternal) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.handler.handle(new InterfaceC76255b.l(context, url, isExternal));
    }

    /* renamed from: i */
    public final void m238894i() {
        this.handler.handle(InterfaceC76255b.m.f309363a);
    }

    /* renamed from: j */
    public final void m238895j(int unseenNotifications, int unreadConversations) {
        this.handler.handle(new InterfaceC76255b.t(unseenNotifications, unreadConversations));
    }

    /* renamed from: k */
    public final void m238896k() {
        this.handler.handle(InterfaceC76255b.d.f309346a);
    }

    /* renamed from: l */
    public final void m238897l(@NotNull Context context, @NotNull String title, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.handler.handle(new InterfaceC76255b.e(context, title, url));
    }

    /* renamed from: m */
    public final void m238898m(@NotNull Context context, @NotNull String messageId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.handler.handle(new InterfaceC76255b.n(context, messageId));
    }

    /* renamed from: n */
    public final void m238899n(@NotNull Context context, @NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.handler.handle(new InterfaceC76255b.f(context, deeplink));
    }

    /* renamed from: o */
    public final void m238900o(@NotNull InterfaceC71247a.a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.handler.handle(new InterfaceC76255b.o(source));
    }

    /* renamed from: p */
    public final void m238901p(@NotNull EnumC76260g component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.handler.handle(new InterfaceC76255b.r(component));
    }

    /* renamed from: q */
    public final void m238902q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.handler.handle(new InterfaceC76255b.s(context));
    }

    /* renamed from: r */
    public final void m238903r(@NotNull Context context, @NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.handler.handle(new InterfaceC76255b.p(context, deeplink));
    }

    /* renamed from: s */
    public final void m238904s(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.handler.handle(new InterfaceC76255b.q(context, url));
    }
}
