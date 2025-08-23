package com.expedia.bookings.activity;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4095g1;
import com.expedia.bookings.activity.TravelerChatActivity;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.launch.models.TravelChatIntentData;
import dy2.C23686b;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: TravelerChatActivity.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/activity/TravelerChatActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "chatBotWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "getChatBotWebViewLauncher", "()Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;", "setChatBotWebViewLauncher", "(Lcom/expedia/bookings/androidcommon/utils/ChatBotWebViewLauncher;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerChatActivity extends Hilt_TravelerChatActivity {
    public static final int $stable = 8;
    public ChatBotWebViewLauncher chatBotWebViewLauncher;

    @NotNull
    public final ChatBotWebViewLauncher getChatBotWebViewLauncher() {
        ChatBotWebViewLauncher chatBotWebViewLauncher = this.chatBotWebViewLauncher;
        if (chatBotWebViewLauncher != null) {
            return chatBotWebViewLauncher;
        }
        Intrinsics.m123828w("chatBotWebViewLauncher");
        return null;
    }

    @Override // com.expedia.bookings.activity.Hilt_TravelerChatActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final TravelChatIntentData travelChatIntentData = (TravelChatIntentData) getIntent().getParcelableExtra(Constants.ARG_TRAVEL_CHAT_DATA);
        C21021e.m61612b(this, null, C76975c.m241306c(420502224, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.TravelerChatActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(420502224, i14, -1, "com.expedia.bookings.activity.TravelerChatActivity.onCreate.<anonymous> (TravelerChatActivity.kt:25)");
                }
                C33416e c33416e = C33416e.f126056a;
                final TravelerChatActivity travelerChatActivity = TravelerChatActivity.this;
                final TravelChatIntentData travelChatIntentData2 = travelChatIntentData;
                c33416e.m99020b(C76975c.m241308e(2003186808, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.TravelerChatActivity.onCreate.1.1

                    /* compiled from: TravelerChatActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.activity.TravelerChatActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C893831 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ TravelChatIntentData $travelChatData;
                        final /* synthetic */ TravelerChatActivity this$0;

                        public C893831(TravelerChatActivity travelerChatActivity, TravelChatIntentData travelChatIntentData) {
                            this.this$0 = travelerChatActivity;
                            this.$travelChatData = travelChatIntentData;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(TravelerChatActivity travelerChatActivity, TravelChatIntentData travelChatIntentData, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            ChatBotWebViewLauncher chatBotWebViewLauncher = travelerChatActivity.getChatBotWebViewLauncher();
                            String strM37115c = travelChatIntentData != null ? travelChatIntentData.getTitle() : null;
                            String str = strM37115c == null ? "" : strM37115c;
                            String strM37114b = travelChatIntentData != null ? travelChatIntentData.getPageName() : null;
                            chatBotWebViewLauncher.launchChatBotWebView(travelerChatActivity, it, str, strM37114b == null ? "" : strM37114b, travelChatIntentData != null ? travelChatIntentData.getTrackingPageName() : null);
                            Unit unit = Unit.f159932a;
                            travelerChatActivity.finish();
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-892697757, i14, -1, "com.expedia.bookings.activity.TravelerChatActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TravelerChatActivity.kt:27)");
                            }
                            String strValueOf = String.valueOf(((TravelerChatActivityViewModel) new C4095g1(this.this$0).m18687a(TravelerChatActivityViewModel.class)).getFirebaseTokenKeeper().getTokenValue());
                            TravelChatIntentData travelChatIntentData = this.$travelChatData;
                            interfaceC3048a.mo12271u(-134643357);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$travelChatData);
                            final TravelerChatActivity travelerChatActivity = this.this$0;
                            final TravelChatIntentData travelChatIntentData2 = this.$travelChatData;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.bookings.activity.t
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return TravelerChatActivity.C99301.AnonymousClass1.C893831.invoke$lambda$2$lambda$1(travelerChatActivity, travelChatIntentData2, (String) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C23686b.m69634b(strValueOf, travelChatIntentData, (Function1) objMo12199O, interfaceC3048a, TravelChatIntentData.f46289h << 3);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(2003186808, i15, -1, "com.expedia.bookings.activity.TravelerChatActivity.onCreate.<anonymous>.<anonymous> (TravelerChatActivity.kt:26)");
                        }
                        AppThemeKt.AppTheme(C76975c.m241308e(-892697757, true, new C893831(travelerChatActivity, travelChatIntentData2), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setChatBotWebViewLauncher(@NotNull ChatBotWebViewLauncher chatBotWebViewLauncher) {
        Intrinsics.checkNotNullParameter(chatBotWebViewLauncher, "<set-?>");
        this.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }
}
