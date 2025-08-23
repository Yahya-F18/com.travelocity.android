package fz2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ox2.C58506a;
import ox2.C58507b;
import p618te.VacChatConfigFragment;

/* compiled from: MenuSettingsUtil.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bR\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lfz2/m;", "", "Lte/y1$c;", "notificationConfig", "<init>", "(Lte/y1$c;)V", "", "b", "()V", "Landroid/content/Context;", "appContext", "", "conversationType", "e", "(Landroid/content/Context;Ljava/lang/String;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfz2/f;", "Lfz2/f;", "audioPlayer", "Ljava/lang/String;", "audioUrl", "Z", "enableSound", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.m */
/* loaded from: classes2.dex */
public final class C28633m {

    /* renamed from: a, reason: from kotlin metadata */
    public C28626f audioPlayer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String audioUrl;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean enableSound;

    public C28633m(VacChatConfigFragment.NotificationConfig notificationConfig) {
        this.audioUrl = "";
        if (notificationConfig != null) {
            String audioUrl = notificationConfig.getAudioUrl();
            this.audioUrl = audioUrl != null ? audioUrl : "";
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnableSound() {
        return this.enableSound;
    }

    /* renamed from: b */
    public final void m85285b() {
        this.audioPlayer = new C28626f(this.audioUrl);
    }

    /* renamed from: c */
    public final void m85286c() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C28626f c28626f = this.audioPlayer;
        if (c28626f == null) {
            Intrinsics.m123828w("audioPlayer");
            c28626f = null;
        }
        c28626f.m85245e();
    }

    /* renamed from: d */
    public final void m85287d(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        this.enableSound = C58507b.INSTANCE.m182874b(appContext, C58506a.f232682a.m182871b(conversationType), true);
    }

    /* renamed from: e */
    public final void m85288e(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        C58507b.Companion companion = C58507b.INSTANCE;
        C58506a c58506a = C58506a.f232682a;
        boolean zM182874b = companion.m182874b(appContext, c58506a.m182871b(conversationType), false);
        companion.m182877e(appContext, c58506a.m182871b(conversationType), !zM182874b);
        this.enableSound = !zM182874b;
        C28626f c28626f = this.audioPlayer;
        if (c28626f != null) {
            if (c28626f == null) {
                Intrinsics.m123828w("audioPlayer");
                c28626f = null;
            }
            c28626f.m85247j();
        }
    }
}
