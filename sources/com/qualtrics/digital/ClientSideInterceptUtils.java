package com.qualtrics.digital;

import android.content.Context;
import com.google.gson.C19435m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes11.dex */
public class ClientSideInterceptUtils {
    private static ClientSideInterceptUtils mInstance;
    IHydratedDCFRequest contactFrequencyRequest;
    Set<String> cstInterceptsWithDCFEnabled;
    ClientCallbackUtils mClientCallbackUtils;
    private ArrayList<ClientSideIntercept> mInitializedClientSideIntercepts;
    Map<String, InterceptDefinition> mInterceptDefinitions;
    Map<String, ActionSet> mPassingActionSets;
    Map<String, CSTActionSet> mPassingCSTActionSets;
    Properties mProperties;
    SDKUtils mSDKUtils;
    String mSurveyBaseUrl;
    Map<String, XmdAttributes> passingActionSetXmdAttributes;
    Map<String, TargetingResult> targetingResults;

    public ClientSideInterceptUtils() {
        this.mProperties = Qualtrics.instance().properties;
        this.mSDKUtils = SDKUtils.instance();
        this.mClientCallbackUtils = ClientCallbackUtils.instance();
        this.mInitializedClientSideIntercepts = new ArrayList<>();
        this.mInterceptDefinitions = new HashMap();
        this.cstInterceptsWithDCFEnabled = new HashSet();
        this.mPassingActionSets = new HashMap();
        this.mPassingCSTActionSets = new HashMap();
        this.targetingResults = new HashMap();
        this.passingActionSetXmdAttributes = new HashMap();
    }

    /* renamed from: c */
    public static /* synthetic */ void m56141c(ClientSideInterceptUtils clientSideInterceptUtils, String str, TargetingResult targetingResult) {
        clientSideInterceptUtils.targetingResults.put(str, targetingResult);
        clientSideInterceptUtils.mClientCallbackUtils.callMasterEvaluateCallback(clientSideInterceptUtils.targetingResults);
    }

    public static ClientSideInterceptUtils instance() {
        if (mInstance == null) {
            mInstance = new ClientSideInterceptUtils();
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postErrorLog(String str, String str2, Throwable th4) {
        this.mSDKUtils.postErrorLog(String.format("%s interceptId:%s", str, str2), th4);
    }

    public boolean displayAllPassingIntercepts(Context context, int i14, boolean z14) {
        String str;
        if (new HashSet(this.mPassingActionSets.keySet()).isEmpty()) {
            return false;
        }
        boolean zDisplayNotificationIntercepts = displayNotificationIntercepts(context, i14, z14);
        Map<String, ActionSet> nonNotificationActionSets = getNonNotificationActionSets();
        Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = it.next().InterceptID;
            if (nonNotificationActionSets.containsKey(str)) {
                break;
            }
        }
        boolean zDisplayIntercept = str != null ? displayIntercept(context, str, i14, z14) : false;
        this.mPassingActionSets.clear();
        return zDisplayNotificationIntercepts || zDisplayIntercept;
    }

    public boolean displayIntercept(Context context, String str, int i14, boolean z14) {
        ActionSet actionSet = this.mPassingActionSets.get(str);
        if (actionSet == null) {
            return false;
        }
        if (this.passingActionSetXmdAttributes.containsKey(str)) {
            this.passingActionSetXmdAttributes.get(str).SurveyId = actionSet.Target.PrimaryElement;
        }
        boolean zDisplay = actionSet.display(context, i14, z14);
        this.mPassingActionSets.remove(str);
        Qualtrics.instance().properties.setLastDisplayTimeForIntercept(str);
        return zDisplay;
    }

    public boolean displayNotificationIntercepts(Context context, int i14, boolean z14) {
        Map<String, ActionSet> notificationActionSets = getNotificationActionSets();
        boolean z15 = false;
        if (!notificationActionSets.isEmpty()) {
            Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
            while (it.hasNext()) {
                String str = it.next().InterceptID;
                if (notificationActionSets.containsKey(str) && displayIntercept(context, str, i14, z14)) {
                    z15 = true;
                }
            }
        }
        return z15;
    }

    public boolean doAnyInterceptsHaveDCFEnabled() {
        return this.cstInterceptsWithDCFEnabled.size() > 0;
    }

    public void evaluateAllClientSideIntercepts(final IMakeDCFRequestCallback iMakeDCFRequestCallback) throws NumberFormatException {
        this.mPassingActionSets.clear();
        this.mPassingCSTActionSets.clear();
        this.targetingResults.clear();
        if (this.mInitializedClientSideIntercepts.isEmpty()) {
            this.targetingResults.put("Error", new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, no initialized intercept found")));
            this.mClientCallbackUtils.callEvaluateProjectCallback(this.targetingResults);
            return;
        }
        Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
        while (it.hasNext()) {
            evaluateClientSideInterceptLogic(it.next().InterceptID);
        }
        if (iMakeDCFRequestCallback == null) {
            HashMap map = new HashMap();
            for (String str : this.mPassingCSTActionSets.keySet()) {
                map.put(str, Boolean.TRUE);
                fetchCreativeDefinition(str);
            }
            return;
        }
        final HashMap map2 = new HashMap();
        for (String str2 : this.mPassingCSTActionSets.keySet()) {
            map2.put(str2, this.mPassingCSTActionSets.get(str2).ActionSetID);
        }
        setContactFrequencyRequest(new IHydratedDCFRequest() { // from class: com.qualtrics.digital.c
            @Override // com.qualtrics.digital.IHydratedDCFRequest
            public final void run() {
                iMakeDCFRequestCallback.run(map2);
            }
        });
        iMakeDCFRequestCallback.run(map2);
    }

    public void evaluateClientSideIntercept(String str, final IMakeDCFRequestCallback iMakeDCFRequestCallback) throws NumberFormatException {
        this.mPassingActionSets.clear();
        this.mPassingCSTActionSets.clear();
        this.targetingResults.clear();
        if (this.mInitializedClientSideIntercepts.isEmpty()) {
            this.mClientCallbackUtils.callEvaluateInterceptCallback(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, no initialized intercept found")));
            return;
        }
        evaluateClientSideInterceptLogic(str);
        if (iMakeDCFRequestCallback == null) {
            fetchCreativeDefinition(str);
            return;
        }
        final HashMap map = new HashMap();
        map.put(str, this.mPassingCSTActionSets.get(str).ActionSetID);
        setContactFrequencyRequest(new IHydratedDCFRequest() { // from class: com.qualtrics.digital.b
            @Override // com.qualtrics.digital.IHydratedDCFRequest
            public final void run() {
                iMakeDCFRequestCallback.run(map);
            }
        });
        iMakeDCFRequestCallback.run(map);
    }

    public void evaluateClientSideInterceptLogic(final String str) {
        IQualtricsCallback iQualtricsCallback = new IQualtricsCallback() { // from class: com.qualtrics.digital.a
            @Override // com.qualtrics.digital.IQualtricsCallback
            public final void run(TargetingResult targetingResult) {
                ClientSideInterceptUtils.m56141c(this.f66489a, str, targetingResult);
            }
        };
        ClientSideIntercept clientSideInterceptFindMatchingIntercept = findMatchingIntercept(str);
        if (clientSideInterceptFindMatchingIntercept == null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Cannot evaluate logic, intercept does not exist or has not been loaded yet"), str, null, null, null));
            return;
        }
        if (!clientSideInterceptFindMatchingIntercept.Active.booleanValue()) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.inactive, null, null, str, null, null, null));
            return;
        }
        if (shouldPreventRepeatedDisplay(clientSideInterceptFindMatchingIntercept.PreventRepeatedDisplay, clientSideInterceptFindMatchingIntercept.InterceptID)) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.multipleDisplayPrevented, null, null, str, null, null, null));
            return;
        }
        if (!clientSideInterceptFindMatchingIntercept.LogicTree.evaluate()) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null, str, null, null, null));
            return;
        }
        CSTActionSet cSTActionSetFindFirstPassingActionSet = findFirstPassingActionSet(clientSideInterceptFindMatchingIntercept);
        if (cSTActionSetFindFirstPassingActionSet == null) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null, str, null, null, null));
            return;
        }
        this.mPassingCSTActionSets.put(str, cSTActionSetFindFirstPassingActionSet);
        if (clientSideInterceptFindMatchingIntercept.DistributionID == null || clientSideInterceptFindMatchingIntercept.ContactID == null || clientSideInterceptFindMatchingIntercept.DirectoryID == null) {
            return;
        }
        XmdAttributes xmdAttributes = new XmdAttributes();
        xmdAttributes.DistributionId = clientSideInterceptFindMatchingIntercept.DistributionID;
        xmdAttributes.ContactId = clientSideInterceptFindMatchingIntercept.ContactID;
        xmdAttributes.DirectoryId = clientSideInterceptFindMatchingIntercept.DirectoryID;
        this.passingActionSetXmdAttributes.put(str, xmdAttributes);
    }

    public void fetchAllInterceptDefinitions() throws NumberFormatException {
        this.mInterceptDefinitions.clear();
        final HashMap map = new HashMap();
        this.mClientCallbackUtils.setTotalNumIntercepts(this.mInitializedClientSideIntercepts.size());
        Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
        while (it.hasNext()) {
            final ClientSideIntercept next = it.next();
            fetchIntercept(next, new IQualtricsInitializationCallback() { // from class: com.qualtrics.digital.ClientSideInterceptUtils.1
                @Override // com.qualtrics.digital.IQualtricsInitializationCallback
                public void run(InitializationResult initializationResult) {
                    map.put(next.InterceptID, initializationResult);
                    ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
                    clientSideInterceptUtils.mClientCallbackUtils.runLoadProjectCallbackIfAllInterceptsFetched(map, clientSideInterceptUtils.mInterceptDefinitions);
                }
            });
        }
    }

    public void fetchCreativeDefinition(final String str) throws NumberFormatException {
        final CSTActionSet cSTActionSet = this.mPassingCSTActionSets.get(str);
        Callback<C19435m> callback = new Callback<C19435m>() { // from class: com.qualtrics.digital.ClientSideInterceptUtils.3
            @Override // retrofit2.Callback
            public void onFailure(Call<C19435m> call, Throwable th4) {
                ClientSideInterceptUtils.this.targetingResults.put(str, new TargetingResult(TargetingResultStatus.error, null, new Exception("Failed to load creative definition, network request failed"), str, null, null, null));
                ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
                clientSideInterceptUtils.mClientCallbackUtils.callMasterEvaluateCallback(clientSideInterceptUtils.targetingResults);
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<C19435m> call, Response<C19435m> response) {
                Creative decodedCreativeDefinition = DecoderUtils.getDecodedCreativeDefinition(response);
                if (decodedCreativeDefinition == null) {
                    Exception exc = new Exception("Failed to load creative definition, creative JSON contains invalid type");
                    ClientSideInterceptUtils.this.postErrorLog("Failed to load creative definition, creative JSON contains invalid type", str, exc);
                    ClientSideInterceptUtils.this.targetingResults.put(str, new TargetingResult(TargetingResultStatus.error, null, exc, str, null, null, null));
                    return;
                }
                ClientSideInterceptUtils.this.populateTriggeredActionSet(str, cSTActionSet.ActionSetID, decodedCreativeDefinition);
                if (ClientSideInterceptUtils.this.mPassingActionSets.get(str) == null) {
                    Exception exc2 = new Exception("Evaluation was called on intercept before intercept was done loading");
                    ClientSideInterceptUtils.this.postErrorLog("Evaluation was called on intercept before intercept was done loading", str, exc2);
                    ClientSideInterceptUtils.this.targetingResults.put(str, new TargetingResult(TargetingResultStatus.error, null, exc2, str, null, null, null));
                    return;
                }
                TargetingResultStatus targetingResultStatus = TargetingResultStatus.passed;
                String targetUrl = ClientSideInterceptUtils.this.mPassingActionSets.get(str).getTargetUrl();
                String str2 = str;
                CSTActionSet cSTActionSet2 = cSTActionSet;
                CSTCreative cSTCreative = cSTActionSet2.Creative;
                ClientSideInterceptUtils.this.targetingResults.put(str, new TargetingResult(targetingResultStatus, targetUrl, null, str2, cSTCreative.f66486ID, cSTActionSet2.ActionSetID, CreativeTypes.getCreativeTypeFromName(cSTCreative.Type)));
                ClientSideInterceptUtils clientSideInterceptUtils = ClientSideInterceptUtils.this;
                clientSideInterceptUtils.mClientCallbackUtils.callMasterEvaluateCallback(clientSideInterceptUtils.targetingResults);
            }
        };
        try {
            this.mSDKUtils.getCreativeDefinition(cSTActionSet.Creative.f66486ID, Integer.parseInt(cSTActionSet.Creative.Revision), str, callback);
        } catch (Exception unused) {
            Exception exc = new Exception("Action set revision not parsable");
            postErrorLog("Action set revision not parsable", str, exc);
            this.targetingResults.put(str, new TargetingResult(TargetingResultStatus.error, null, exc, str, null, null, null));
        }
    }

    public void fetchIntercept(final ClientSideIntercept clientSideIntercept, final IQualtricsInitializationCallback iQualtricsInitializationCallback) throws NumberFormatException {
        if (!clientSideIntercept.Active.booleanValue()) {
            iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Intercept is inactive"));
            return;
        }
        try {
            int i14 = Integer.parseInt(clientSideIntercept.InterceptRevision);
            this.mSDKUtils.getInterceptDefinition(clientSideIntercept.InterceptID, i14, new Callback<Intercept>() { // from class: com.qualtrics.digital.ClientSideInterceptUtils.2
                @Override // retrofit2.Callback
                public void onFailure(Call<Intercept> call, Throwable th4) {
                    iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error loading intercept"));
                }

                @Override // retrofit2.Callback
                public void onResponse(Call<Intercept> call, Response<Intercept> response) {
                    try {
                        InterceptDefinition interceptDefinition = response.body().getInterceptDefinition();
                        interceptDefinition.setSurveyBaseUrl(ClientSideInterceptUtils.this.mSurveyBaseUrl);
                        ClientSideInterceptUtils.this.mInterceptDefinitions.put(clientSideIntercept.InterceptID, interceptDefinition);
                        iQualtricsInitializationCallback.run(new InitializationResult(Boolean.TRUE, "Qualtrics: Intercept has been loaded"));
                    } catch (Exception e14) {
                        ClientSideInterceptUtils.this.postErrorLog("Unable to decode intercept definition", clientSideIntercept.InterceptID, e14);
                        iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error loading intercept"));
                    }
                }
            });
        } catch (Exception e14) {
            postErrorLog("Unable to parse intercept revision", clientSideIntercept.InterceptID, e14);
            iQualtricsInitializationCallback.run(new InitializationResult(Boolean.FALSE, "Qualtrics: Error parsing revision for intercept"));
        }
    }

    public void findClientSideInterceptsWithDCF() {
        this.cstInterceptsWithDCFEnabled.clear();
        Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
        while (it.hasNext()) {
            ClientSideIntercept next = it.next();
            if (next.ContactFrequencyRulesEnabled.booleanValue()) {
                this.cstInterceptsWithDCFEnabled.add(next.InterceptID);
            }
        }
    }

    public CSTActionSet findFirstPassingActionSet(ClientSideIntercept clientSideIntercept) {
        ArrayList<CSTActionSet> arrayList = clientSideIntercept.ActionSets;
        if (clientSideIntercept.RandomizedActionSets.booleanValue()) {
            Collections.shuffle(arrayList);
        }
        if (arrayList == null) {
            return null;
        }
        Iterator<CSTActionSet> it = arrayList.iterator();
        while (it.hasNext()) {
            CSTActionSet next = it.next();
            if (next.LogicTree.evaluate()) {
                return next;
            }
        }
        return null;
    }

    public ClientSideIntercept findMatchingIntercept(String str) {
        Iterator<ClientSideIntercept> it = this.mInitializedClientSideIntercepts.iterator();
        while (it.hasNext()) {
            ClientSideIntercept next = it.next();
            if (next.InterceptID.equals(str)) {
                return next;
            }
        }
        return null;
    }

    public Map<String, ActionSet> getNonNotificationActionSets() {
        HashMap map = new HashMap();
        for (String str : this.mPassingActionSets.keySet()) {
            ActionSet actionSet = this.mPassingActionSets.get(str);
            if (actionSet.mCreative.getCreativeType() != CreativeType.MobileNotification) {
                map.put(str, actionSet);
            }
        }
        return map;
    }

    public Map<String, ActionSet> getNotificationActionSets() {
        HashMap map = new HashMap();
        for (String str : this.mPassingActionSets.keySet()) {
            ActionSet actionSet = this.mPassingActionSets.get(str);
            if (actionSet.mCreative.getCreativeType() == CreativeType.MobileNotification) {
                map.put(str, actionSet);
            }
        }
        return map;
    }

    public String getQTouchpoint(String str) {
        XmdAttributes xmdAttributes = this.passingActionSetXmdAttributes.get(str);
        if (xmdAttributes == null) {
            return null;
        }
        return xmdAttributes.DistributionId + "_" + xmdAttributes.ContactId + "_" + xmdAttributes.DirectoryId;
    }

    public void populateTriggeredActionSet(String str, String str2, Creative creative) {
        InterceptDefinition interceptDefinition = this.mInterceptDefinitions.get(str);
        if (interceptDefinition == null) {
            return;
        }
        Iterator<ActionSet> it = interceptDefinition.ActionSets.iterator();
        while (it.hasNext()) {
            ActionSet next = it.next();
            if (next.f66485ID.equals(str2)) {
                next.InterceptID = str;
                next.mCreative = creative;
                next.mSurveyBaseUrl = interceptDefinition.getSurveyBaseUrl();
                this.mPassingActionSets.put(str, next);
                return;
            }
        }
    }

    public void setContactFrequencyRequest(IHydratedDCFRequest iHydratedDCFRequest) {
        this.contactFrequencyRequest = iHydratedDCFRequest;
    }

    public void setInitializedClientSideIntercepts(ArrayList<ClientSideIntercept> arrayList) {
        this.mInitializedClientSideIntercepts = arrayList;
    }

    public void setSurveyBaseUrl(String str) {
        this.mSurveyBaseUrl = str;
    }

    public boolean shouldPreventRepeatedDisplay(String str, String str2) throws NumberFormatException {
        try {
            double d14 = Double.parseDouble(str);
            long lastDisplayTimeForIntercept = this.mProperties.getLastDisplayTimeForIntercept(str2);
            return lastDisplayTimeForIntercept != Long.MAX_VALUE && lastDisplayTimeForIntercept + ((long) ((((d14 * 24.0d) * 60.0d) * 60.0d) * 1000.0d)) > System.currentTimeMillis();
        } catch (Exception e14) {
            postErrorLog(String.format("Encountered error while parsing PRD: %s intercept:%s", str, str2), str2, e14);
            return true;
        }
    }

    public ClientSideInterceptUtils(Properties properties, SDKUtils sDKUtils, ClientCallbackUtils clientCallbackUtils) {
        this.mProperties = properties;
        this.mSDKUtils = sDKUtils;
        this.mClientCallbackUtils = clientCallbackUtils;
        this.mInitializedClientSideIntercepts = new ArrayList<>();
        this.mInterceptDefinitions = new HashMap();
        this.cstInterceptsWithDCFEnabled = new HashSet();
        this.mPassingActionSets = new HashMap();
        this.mPassingCSTActionSets = new HashMap();
        this.targetingResults = new HashMap();
        this.passingActionSetXmdAttributes = new HashMap();
    }
}
