package kotlin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC21010a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90396i;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* compiled from: VoiceToTextRecognizer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a:\u0010\t\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a:\u0010\u000b\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "Lcz2/a;", "Lkotlin/ParameterName;", "name", "state", "", "speechRecognizerState", "", "startVoiceRecognition", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "d", "permissionGranted", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cz2.f, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90401f {
    /* renamed from: d */
    public static final void m61593d(@NotNull final Function1<? super AbstractC21010a, Unit> speechRecognizerState, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(speechRecognizerState, "speechRecognizerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-985645918);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(speechRecognizerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-985645918, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.speechrecogniser.InitiateSpeechToText (VoiceToTextRecognizer.kt:47)");
            }
            SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", Locale.getDefault());
            intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
            speechRecognizerCreateSpeechRecognizer.setRecognitionListener(new a(speechRecognizerState));
            if (z14) {
                speechRecognizerCreateSpeechRecognizer.startListening(intent);
            } else {
                speechRecognizerCreateSpeechRecognizer.stopListening();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cz2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90401f.m61594e(speechRecognizerState, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m61594e(Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61593d(function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m61595f(@NotNull final Function1<? super AbstractC21010a, Unit> speechRecognizerState, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(speechRecognizerState, "speechRecognizerState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1115764822);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(speechRecognizerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1115764822, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.speechrecogniser.StartVoiceRecognition (VoiceToTextRecognizer.kt:20)");
            }
            interfaceC3048aMo12172C.mo12271u(-611699347);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-611697386);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-611695284);
                boolean z15 = (i15 & 14) == 4;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: cz2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C90401f.m61598i(speechRecognizerState, interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90396i.m26239o((Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (m61596g(interfaceC53449i1)) {
                m61593d(speechRecognizerState, z14, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cz2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90401f.m61599j(speechRecognizerState, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final boolean m61596g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m61597h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m61598i(Function1 function1, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m61597h(interfaceC53449i1, z14);
        if (m61596g(interfaceC53449i1)) {
            return Unit.f159932a;
        }
        function1.invoke(new AbstractC21010a.a(EnumC21011b.f72485d));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m61599j(Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m61595f(function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* compiled from: VoiceToTextRecognizer.kt */
    @Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"cz2/f$a", "Landroid/speech/RecognitionListener;", "Landroid/os/Bundle;", "p0", "", "onReadyForSpeech", "(Landroid/os/Bundle;)V", "onBeginningOfSpeech", "()V", "", "rmsNumber", "onRmsChanged", "(F)V", "", "bufferByteArray", "onBufferReceived", "([B)V", "onEndOfSpeech", "", "errorNumber", "onError", "(I)V", "bundle", "onResults", "onPartialResults", "eventNumber", "onEvent", "(ILandroid/os/Bundle;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz2.f$a */
    public static final class a implements RecognitionListener {

        /* renamed from: a */
        public final /* synthetic */ Function1<AbstractC21010a, Unit> f72497a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AbstractC21010a, Unit> function1) {
            this.f72497a = function1;
        }

        @Override // android.speech.RecognitionListener
        public void onError(int errorNumber) {
            this.f72497a.invoke(new AbstractC21010a.a(EnumC21011b.f72486e));
            this.f72497a.invoke(AbstractC21010a.d.f72484a);
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            List listM123527n;
            ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("results_recognition") : null;
            Function1<AbstractC21010a, Unit> function1 = this.f72497a;
            if (stringArrayList == null || (listM123527n = CollectionsKt.m123352q1(stringArrayList)) == null) {
                listM123527n = C41063f.m123527n();
            }
            function1.invoke(new AbstractC21010a.b(listM123527n));
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle p04) {
            this.f72497a.invoke(AbstractC21010a.c.f72483a);
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            List listM123527n;
            ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("results_recognition") : null;
            Function1<AbstractC21010a, Unit> function1 = this.f72497a;
            if (stringArrayList == null || (listM123527n = CollectionsKt.m123352q1(stringArrayList)) == null) {
                listM123527n = C41063f.m123527n();
            }
            function1.invoke(new AbstractC21010a.b(listM123527n));
            this.f72497a.invoke(AbstractC21010a.d.f72484a);
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
        }

        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bufferByteArray) {
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float rmsNumber) {
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int eventNumber, Bundle bundle) {
        }
    }
}
