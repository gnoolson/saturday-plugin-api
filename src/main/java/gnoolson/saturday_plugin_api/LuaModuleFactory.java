package gnoolson.saturday_plugin_api;

public interface LuaModuleFactory {

    LuaModule getInstance(String scriptId, AsyncLuaCallbackExecutor asyncLuaCallbackExecutor);

}
