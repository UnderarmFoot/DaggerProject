## Что сделано

Создан многомодульный проект из 3 модулей:

- `app`
- `core`
- `feature:home`

## `core`

В `core` сделан сетевой слой:

- два `Retrofit` объекта;
- два API-интерфейса;
- два data source;
- `CoreComponent`;
- `NetworkModule`;
- `DataSourceModule`;
- qualifiers для разных серверов.

## `feature:home`

В `feature:home` сделана простая фича:

- `HomeComponent`;
- `HomeDependencies`;
- `HomeRepository`;
- `HomeRepositoryImpl`;
- `LoadHomeUseCase`.

Фича получает зависимости из `core` через Dagger.

## `app`

В `app` сделан root DI-слой:

- `AppComponent`;
- `Application` класс;
- создание и связка компонентов.
