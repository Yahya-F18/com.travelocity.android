package by2;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.C3733c;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.virtualAgent.C9484R;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ChatbotIntentValueInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelChatIntentBuilder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lby2/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "pageName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lby2/a;", "title", "d", "", "Lmd0/oz;", "intentMessage", "b", "(Ljava/util/List;)Lby2/a;", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/content/Intent;", "", "e", "()V", "Landroid/content/Context;", "Ljava/lang/String;", "trackingPageName", "Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: by2.a */
/* loaded from: classes2.dex */
public final class C7209a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public String title;

    /* renamed from: c, reason: from kotlin metadata */
    public String pageName;

    /* renamed from: d, reason: from kotlin metadata */
    public String trackingPageName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<ChatbotIntentValueInput> intentMessage;

    public C7209a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.intentMessage = C41063f.m123527n();
    }

    @NotNull
    /* renamed from: a */
    public final Intent m30516a() {
        if (this.pageName == null) {
            throw new IllegalArgumentException("Page name must be set before building the intent.");
        }
        Intent intent = new Intent();
        intent.setClassName(this.context, "com.expedia.bookings.activity.TravelerChatActivity");
        intent.putExtra(Constants.ARG_TRAVEL_CHAT_DATA, new TravelChatIntentData(this.title, this.pageName, this.trackingPageName, this.intentMessage));
        return intent;
    }

    @NotNull
    /* renamed from: b */
    public final C7209a m30517b(List<ChatbotIntentValueInput> intentMessage) {
        if (intentMessage == null) {
            intentMessage = C41063f.m123527n();
        }
        this.intentMessage = intentMessage;
        return this;
    }

    @NotNull
    /* renamed from: c */
    public final C7209a m30518c(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        return this;
    }

    @NotNull
    /* renamed from: d */
    public final C7209a m30519d(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        return this;
    }

    /* renamed from: e */
    public final void m30520e() {
        this.context.startActivity(m30516a(), C3733c.m16230a(this.context, C9484R.anim.slide_up_partially, C9484R.anim.slide_down_partially).mo16232c());
    }
}
