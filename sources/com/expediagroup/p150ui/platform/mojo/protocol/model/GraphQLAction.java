package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({GraphQLAction.JSON_PROPERTY_DOCUMENT, GraphQLAction.JSON_PROPERTY_OPERATION_NAME, GraphQLAction.JSON_PROPERTY_VARIABLES, GraphQLAction.JSON_PROPERTY_EXTENSIONS, GraphQLAction.JSON_PROPERTY_ASSUME_BOOLEAN_SUCCESS_RESPONSE, "onSuccess", "onFailure"})
/* loaded from: classes6.dex */
public class GraphQLAction extends Action {
    public static final String JSON_PROPERTY_ASSUME_BOOLEAN_SUCCESS_RESPONSE = "assumeBooleanSuccessResponse";
    public static final String JSON_PROPERTY_DOCUMENT = "document";
    public static final String JSON_PROPERTY_EXTENSIONS = "extensions";
    public static final String JSON_PROPERTY_ON_FAILURE = "onFailure";
    public static final String JSON_PROPERTY_ON_SUCCESS = "onSuccess";
    public static final String JSON_PROPERTY_OPERATION_NAME = "operationName";
    public static final String JSON_PROPERTY_VARIABLES = "variables";
    private Boolean assumeBooleanSuccessResponse;
    private String document;
    private String extensions;
    private List<Action> onFailure;
    private List<Action> onSuccess;
    private String operationName;
    private Object variables = null;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public GraphQLAction addOnFailureItem(Action action) {
        if (this.onFailure == null) {
            this.onFailure = new ArrayList();
        }
        this.onFailure.add(action);
        return this;
    }

    public GraphQLAction addOnSuccessItem(Action action) {
        if (this.onSuccess == null) {
            this.onSuccess = new ArrayList();
        }
        this.onSuccess.add(action);
        return this;
    }

    public GraphQLAction assumeBooleanSuccessResponse(Boolean bool) {
        this.assumeBooleanSuccessResponse = bool;
        return this;
    }

    public GraphQLAction document(String str) {
        this.document = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            GraphQLAction graphQLAction = (GraphQLAction) obj;
            if (Objects.equals(this.document, graphQLAction.document) && Objects.equals(this.operationName, graphQLAction.operationName) && Objects.equals(this.variables, graphQLAction.variables) && Objects.equals(this.extensions, graphQLAction.extensions) && Objects.equals(this.assumeBooleanSuccessResponse, graphQLAction.assumeBooleanSuccessResponse) && Objects.equals(this.onSuccess, graphQLAction.onSuccess) && Objects.equals(this.onFailure, graphQLAction.onFailure) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public GraphQLAction extensions(String str) {
        this.extensions = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ASSUME_BOOLEAN_SUCCESS_RESPONSE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getAssumeBooleanSuccessResponse() {
        return this.assumeBooleanSuccessResponse;
    }

    @InterfaceC1166w(JSON_PROPERTY_DOCUMENT)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public String getDocument() {
        return this.document;
    }

    @InterfaceC1166w(JSON_PROPERTY_EXTENSIONS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getExtensions() {
        return this.extensions;
    }

    @InterfaceC1166w("onFailure")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<Action> getOnFailure() {
        return this.onFailure;
    }

    @InterfaceC1166w("onSuccess")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<Action> getOnSuccess() {
        return this.onSuccess;
    }

    @InterfaceC1166w(JSON_PROPERTY_OPERATION_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public String getOperationName() {
        return this.operationName;
    }

    @InterfaceC1166w(JSON_PROPERTY_VARIABLES)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public Object getVariables() {
        return this.variables;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public int hashCode() {
        return Objects.hash(this.document, this.operationName, this.variables, this.extensions, this.assumeBooleanSuccessResponse, this.onSuccess, this.onFailure, Integer.valueOf(super.hashCode()));
    }

    public GraphQLAction onFailure(List<Action> list) {
        this.onFailure = list;
        return this;
    }

    public GraphQLAction onSuccess(List<Action> list) {
        this.onSuccess = list;
        return this;
    }

    public GraphQLAction operationName(String str) {
        this.operationName = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ASSUME_BOOLEAN_SUCCESS_RESPONSE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAssumeBooleanSuccessResponse(Boolean bool) {
        this.assumeBooleanSuccessResponse = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_DOCUMENT)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setDocument(String str) {
        this.document = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_EXTENSIONS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setExtensions(String str) {
        this.extensions = str;
    }

    @InterfaceC1166w("onFailure")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnFailure(List<Action> list) {
        this.onFailure = list;
    }

    @InterfaceC1166w("onSuccess")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setOnSuccess(List<Action> list) {
        this.onSuccess = list;
    }

    @InterfaceC1166w(JSON_PROPERTY_OPERATION_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setOperationName(String str) {
        this.operationName = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_VARIABLES)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setVariables(Object obj) {
        this.variables = obj;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public String toString() {
        return "class GraphQLAction {\n    " + toIndentedString(super.toString()) + "\n    document: " + toIndentedString(this.document) + "\n    operationName: " + toIndentedString(this.operationName) + "\n    variables: " + toIndentedString(this.variables) + "\n    extensions: " + toIndentedString(this.extensions) + "\n    assumeBooleanSuccessResponse: " + toIndentedString(this.assumeBooleanSuccessResponse) + "\n    onSuccess: " + toIndentedString(this.onSuccess) + "\n    onFailure: " + toIndentedString(this.onFailure) + "\n}";
    }

    public GraphQLAction variables(Object obj) {
        this.variables = obj;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Action
    public GraphQLAction name(String str) {
        setName(str);
        return this;
    }
}
