package com.salesforce.marketingcloud.messages.iam;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20167k;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20083f;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.events.InterfaceC20128f;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.messages.iam.InAppMessageManager;
import com.salesforce.marketingcloud.sfmcsdk.SFMCSdkComponents;
import com.salesforce.marketingcloud.sfmcsdk.components.behaviors.Behavior;
import com.salesforce.marketingcloud.sfmcsdk.components.behaviors.BehaviorListener;
import com.salesforce.marketingcloud.sfmcsdk.components.behaviors.BehaviorType;
import com.salesforce.marketingcloud.storage.C20335h;
import java.util.Collection;
import java.util.EnumSet;
import org.json.JSONObject;

@MCKeep
@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class InAppMessageComponent implements InterfaceC20120e, InAppMessageManager, InterfaceC20235i, C20167k.e, InterfaceC20128f, InterfaceC20111b, BehaviorListener {
    static final String EXTRA_MESSAGE_HANDLER = "messageHandler";
    private final C20063b alarmScheduler;
    private final InterfaceC20083f analyticsListener;
    private final C20112c behaviorManager;
    private C20116a configComponent;
    private final Context context;
    private C20163l executors;
    private C20194o imageHandler;
    private final Handler messageDelayHandler;
    C20239m realInAppMessageComponent;
    private final C20335h storage;
    private final C20167k syncRouteComponent;
    private SFMCSdkComponents uSdkComponents;
    private final UrlHandler urlHandler;

    public InAppMessageComponent(Context context, C20335h c20335h, C20063b c20063b, C20167k c20167k, C20112c c20112c, C20194o c20194o, UrlHandler urlHandler, C20163l c20163l, InterfaceC20083f interfaceC20083f, @NonNull C20116a c20116a) {
        this(context, c20335h, c20063b, c20167k, c20112c, c20194o, urlHandler, c20163l, interfaceC20083f, null, c20116a);
    }

    private void subscribeForBehaviours() {
        SFMCSdkComponents sFMCSdkComponents = this.uSdkComponents;
        if (sFMCSdkComponents != null) {
            sFMCSdkComponents.getBehaviorManager().registerForBehaviors(EnumSet.of(BehaviorType.APPLICATION_FOREGROUNDED, BehaviorType.APPLICATION_BACKGROUNDED), this);
        } else {
            this.behaviorManager.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, EnumC20110a.BEHAVIOR_APP_BACKGROUNDED));
        }
    }

    private void unSubscribeForBehaviours() {
        SFMCSdkComponents sFMCSdkComponents = this.uSdkComponents;
        if (sFMCSdkComponents != null) {
            sFMCSdkComponents.getBehaviorManager().unregisterForAllBehaviors(this);
        }
        C20112c c20112c = this.behaviorManager;
        if (c20112c != null) {
            c20112c.m57755a(this);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public boolean canDisplay(@NonNull InAppMessage inAppMessage) {
        C20239m c20239m = this.realInAppMessageComponent;
        return c20239m != null && c20239m.canDisplay(inAppMessage);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public String componentName() {
        return "InAppMessageManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            return c20239m.m58507a();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        if (!C20109b.m57744a(i14, 4096)) {
            if (this.realInAppMessageComponent == null) {
                this.realInAppMessageComponent = new C20239m(this.context, this.storage, this.alarmScheduler, this.imageHandler, this.urlHandler, this.executors, this.analyticsListener, this.messageDelayHandler, this.configComponent);
            }
            subscribeForBehaviours();
            this.syncRouteComponent.m58169a(C20167k.d.inAppMessages, this);
            return;
        }
        this.syncRouteComponent.m58169a(C20167k.d.inAppMessages, (C20167k.e) null);
        unSubscribeForBehaviours();
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.m58514b(C20109b.m57747c(i14, 4096));
            this.realInAppMessageComponent = null;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public int getStatusBarColor() {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            return c20239m.getStatusBarColor();
        }
        return 0;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public Typeface getTypeface() {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            return c20239m.getTypeface();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public void handleMessageFinished(@NonNull InAppMessage inAppMessage, @NonNull C20236j c20236j) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.handleMessageFinished(inAppMessage, c20236j);
        }
    }

    @Override // com.salesforce.marketingcloud.events.InterfaceC20128f
    public void handleOutcomes(@NonNull Collection<String> collection) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.handleOutcomes(collection);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public C20194o imageHandler() {
        C20239m c20239m = this.realInAppMessageComponent;
        return c20239m != null ? c20239m.imageHandler() : this.imageHandler;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        if (C20109b.m57746b(i14, 4096)) {
            this.syncRouteComponent.m58169a(C20167k.d.inAppMessages, this);
            this.realInAppMessageComponent = new C20239m(this.context, this.storage, this.alarmScheduler, this.imageHandler, this.urlHandler, this.executors, this.analyticsListener, this.messageDelayHandler, this.configComponent);
            subscribeForBehaviours();
        }
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            if (enumC20110a == EnumC20110a.BEHAVIOR_APP_FOREGROUNDED) {
                c20239m.m58512b();
            } else if (enumC20110a == EnumC20110a.BEHAVIOR_APP_BACKGROUNDED) {
                c20239m.m58515c();
            }
        }
    }

    @Override // com.salesforce.marketingcloud.C20167k.e
    public void onSyncReceived(@NonNull C20167k.d dVar, @NonNull JSONObject jSONObject) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m == null || dVar != C20167k.d.inAppMessages) {
            return;
        }
        c20239m.m58509a(jSONObject);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setInAppMessageListener(InAppMessageManager.EventListener eventListener) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.setInAppMessageListener(eventListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setStatusBarColor(int i14) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.setStatusBarColor(i14);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void setTypeface(Typeface typeface) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.setTypeface(typeface);
        }
    }

    public void showMessage(InAppMessage inAppMessage) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.m58518d(inAppMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.m58514b(false);
            this.realInAppMessageComponent = null;
        }
        C20167k c20167k = this.syncRouteComponent;
        if (c20167k != null) {
            c20167k.m58169a(C20167k.d.inAppMessages, (C20167k.e) null);
        }
        unSubscribeForBehaviours();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InterfaceC20235i
    public UrlHandler urlHandler() {
        C20239m c20239m = this.realInAppMessageComponent;
        return c20239m != null ? c20239m.urlHandler() : this.urlHandler;
    }

    public InAppMessageComponent(Context context, C20335h c20335h, C20063b c20063b, C20167k c20167k, C20112c c20112c, C20194o c20194o, UrlHandler urlHandler, C20163l c20163l, InterfaceC20083f interfaceC20083f, SFMCSdkComponents sFMCSdkComponents, @NonNull C20116a c20116a) {
        this.messageDelayHandler = new Handler(Looper.getMainLooper());
        this.context = context;
        this.storage = c20335h;
        this.alarmScheduler = c20063b;
        this.syncRouteComponent = c20167k;
        this.behaviorManager = c20112c;
        this.imageHandler = c20194o;
        this.urlHandler = urlHandler;
        this.analyticsListener = interfaceC20083f;
        this.executors = c20163l;
        this.uSdkComponents = sFMCSdkComponents;
        this.configComponent = c20116a;
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.components.behaviors.BehaviorListener
    public void onBehavior(@NonNull Behavior behavior) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            if (behavior instanceof Behavior.AppForegrounded) {
                c20239m.m58512b();
            } else if (behavior instanceof Behavior.AppBackgrounded) {
                c20239m.m58515c();
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.InAppMessageManager
    public void showMessage(@NonNull String str) {
        C20239m c20239m = this.realInAppMessageComponent;
        if (c20239m != null) {
            c20239m.showMessage(str);
        }
    }

    public InAppMessageComponent(C20239m c20239m) {
        this(null, null, null, null, null, null, null, null, null, null);
        this.realInAppMessageComponent = c20239m;
    }
}
